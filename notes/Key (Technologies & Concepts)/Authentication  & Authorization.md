# Authentication & Authorization

**Contents**
1. Fundamentals
2. Authentication Methods: Session, JWT, API Key, mTLS, Passwordless
3. SSO & Identity Protocols: OAuth 2.0, OIDC, SAML and others
4. Digital Certificates & PKI
5. Choosing a Method

---

## 1. Fundamentals

### Authentication vs Authorization

| | Authentication (AuthN) | Authorization (AuthZ) |
|---|---|---|
| Question | **Who are you?** | **What are you allowed to do?** |
| Happens | First | After authentication |
| Failure response | `401 Unauthorized` | `403 Forbidden` |
| Examples | Password, OTP, ID token | Roles, scopes, ACLs, access token |

### Authentication Factors

| Factor | Examples |
|---|---|
| **Something you know** | Password, PIN, security question |
| **Something you have** | Phone (OTP or push), hardware key, smart card |
| **Something you are** | Fingerprint, face, voice |
| **Something you do** (behavioral) | Typing rhythm, gait |
| **Somewhere you are** | Geolocation, IP allow-list |

**MFA (multi-factor authentication)** combines two or more *different* factors, for example a password plus an OTP. Two passwords count as one factor.

### Encoding vs Encryption vs Hashing

| | Reversible? | Key? | Goal | Examples |
|---|---|---|---|---|
| **Encoding** | Yes, by anyone | No | Representation and transport | Base64, URL encoding, UTF-8 |
| **Encryption** | Yes, with the key | Yes | Secrecy | AES, RSA, TLS |
| **Hashing** | No | No (a salt for passwords) | Integrity, password storage | SHA-256, bcrypt, Argon2 |

> A JWT payload is only Base64URL-**encoded**, so anyone can read it. It is **signed**, which stops tampering, but it is not encrypted.

### Password Storage (applies to every method that uses passwords)
- Never store plain text. Store a **slow, salted hash** such as **bcrypt**, **scrypt** or **Argon2**.
- The main threats are phishing, brute force and credential stuffing. Defend with MFA, rate limiting, lockout and breached-password checks.

---

## 2. Authentication Methods

### 2.1 Session-Based Authentication (stateful)

The **server keeps track of who is logged in**. After login, the server creates a session record and gives the browser only a random ID, in a cookie. On every request the browser sends that ID, and the server looks it up.

```
1. Login     Client ── POST /login {user, password} ──► Server
                                                       verifies password
                                                       creates session:
                                                       sess_8f3a… → {userId: 42, role: admin, expires: …}
                                                       stored in memory / Redis / DB
2. Response  Client ◄── Set-Cookie: SESSIONID=8f3a…; HttpOnly; Secure; SameSite=Lax
3. Requests  Client ── GET /orders (Cookie: SESSIONID=8f3a…) ──► Server looks up 8f3a… → userId 42 ✔
4. Logout    Client ── POST /logout ──► Server deletes 8f3a… → that cookie stops working
```

**Key points**
- **The session ID is a meaningless random token.** The real data stays on the server, which makes the approach *stateful*.
- **Cookie flags protect the ID:**
  - `HttpOnly` stops JavaScript from reading it, which blocks theft by XSS.
  - `Secure` sends it over HTTPS only.
  - `SameSite` restricts cross-site sending, which helps against CSRF.
- **Sessions expire in two ways.** An idle timeout ends a session after a period of inactivity. An absolute timeout ends it after a fixed lifetime.
- **Regenerate the ID after login** to prevent session fixation.
- **Scaling:** with multiple servers, keep sessions in a shared store such as Redis, or use sticky sessions.

### 2.2 Token-Based Authentication: JWT (stateless)

After login, the server issues a **signed JWT**. The client sends it on every request as `Authorization: Bearer <token>`. The server verifies the signature and needs **no lookup**.

**Structure:** `header.payload.signature`, with each part Base64URL-encoded.

| Part | Contents |
|---|---|
| **Header** | Algorithm and key ID (`alg: RS256`, `kid: abc123`) |
| **Payload (claims)** | `sub` (user ID), `iss` (issuer), `aud` (audience), `exp` (expiry), `iat` (issued at), `nbf` (not before), plus roles or scopes |
| **Signature** | The header and payload signed with the issuer's key |

> Never put secrets in the payload, because anyone holding the token can read it.

**What the server stores**

| Item | Where |
|---|---|
| **Signing key** (HS256 shared secret, or RS256/ES256 private key) | Auth server only, in a secret manager or KMS |
| **Verification key** (the shared secret, or the public key) | Every service that validates tokens. Public keys are published at a **JWKS** endpoint (`/.well-known/jwks.json`) and cached |
| **The JWT itself** | Not stored. It lives on the client |
| **Refresh tokens, revoked token IDs** | Database or Redis, only if you need logout or revocation |

**What happens when the server receives a JWT**
1. **Extract** the token from the `Authorization` header or cookie.
2. **Split** it into header, payload and signature, then Base64-decode the header and payload. This needs no key.
3. **Verify the signature** with the secret (HS256) or the issuer's public key (RS256). A mismatch means the token was tampered with or forged, so reject with **401**.
4. **Check the claims:**
   - `exp`: the token hasn't expired.
   - `nbf` / `iat`: the token is already valid.
   - `iss` / `aud`: the right issuer created it, for this service.
5. **Optionally check a blocklist**, if the app supports revocation.
6. **Trust the claims**, such as `sub` and `roles`, and attach them to the request context.
7. **Authorize** the request against the endpoint. If the user lacks permission, return **403**. Otherwise process the request.

**Client storage and lifetime**
- **Browser:** use an `HttpOnly`, `Secure`, `SameSite` cookie. Avoid `localStorage`, because injected scripts can read it.
- **Mobile:** use the platform secure store (Keychain or Keystore).
- Keep the **access token short-lived** (5 to 15 minutes) and use a longer-lived **refresh token**, stored server-side and rotated on each use, to get new ones.

**Session vs JWT**

| | Session | JWT |
|---|---|---|
| Where the state lives | Server (session store) | Inside the token; the server is stateless |
| What the client holds | Random ID | Signed token with claims |
| Logout / revoke | Easy: delete the session | Hard: valid until `exp`, unless you keep a blocklist |
| Scaling | Needs a shared store | Any service can verify the signature |
| Cost per request | One store lookup | Signature check only |
| Best fit | Traditional web apps | APIs, mobile clients, microservices |

### 2.3 API Key Authentication

An **API key** is a long random secret that identifies the **calling application**, not a user. It is used for server-to-server calls, usage tracking, rate limiting and billing.

**What the server stores** (one row per key)

| Field | Purpose |
|---|---|
| `key_id` / prefix (for example `sk_live_a1b2`) | Fast lookup |
| `key_hash` | A hash of the key, **never the raw key** |
| `owner / client_id` | Who owns the key |
| `scopes` | What the key may call |
| `rate_limit / plan` | Throttling rules |
| `expires_at`, `revoked`, `created_at`, `last_used_at` | Lifecycle |

- **The key is shown once at creation and only its hash is stored.** A leaked database then exposes no keys. Because the key is long and random, a fast hash (SHA-256) is enough; bcrypt isn't needed.

**What happens on each request**
1. The client sends the key in `x-api-key` or `Authorization: Bearer <key>`.
2. The gateway or middleware finds the row by prefix, hashes the incoming key and compares the hashes in **constant time**, which avoids timing attacks.
3. It checks the key isn't revoked or expired, that its scope covers this endpoint, and the rate limit.
4. It returns **401** for an unknown key and **403** for a known key without permission.

- **Validation happens at the edge:** an API gateway (Kong, Apigee, AWS API Gateway, NGINX) or a middleware filter. Lookups are **cached** in memory or Redis, and revoking a key clears its cache entry.
- **Client storage:** environment variables or a secret manager (Vault, AWS Secrets Manager). Never put a key in source code or front-end code.
- **Limitations:** a key identifies an app, not a user. Keys leak easily and have no built-in expiry. For user-level access, use OAuth 2.0 or JWT.

### 2.4 Client Certificate Authentication (mTLS)

With **mutual TLS**, **both the client and the server present X.509 certificates** during the TLS handshake and each verifies the other against a trusted CA. Normal TLS only authenticates the server.

- **Use cases:** service-to-service traffic in a zero-trust network or service mesh (Istio, Linkerd), banking and B2B APIs, IoT devices.
- **Pros:** very strong, phishing-proof, and identity is checked at the transport layer.
- **Cons:** issuing, rotating and revoking certificates needs PKI work (see section 4), and it suits end users poorly.

### 2.5 Passwordless Authentication

This approach replaces passwords with stronger or simpler factors, which removes phishing, brute-force and credential-stuffing risks.

| Method | How it works |
|---|---|
| **Magic link** | A one-time login link is emailed to the user |
| **OTP** | A one-time code sent by SMS or email, or generated by an authenticator app (TOTP) |
| **Push notification** | The user approves the login on a registered phone |
| **Passkeys (WebAuthn / FIDO2)** | The device creates a **public/private key pair** per site. The server stores only the public key. Login works by signing the server's challenge, unlocked with biometrics or a PIN |
| **Biometrics** | Usually unlocks a device-held key; the biometric data never leaves the device |

> Passkeys are **phishing-resistant**: the key is bound to the site's domain, so a fake site can't use it.

---

## 3. SSO & Identity Protocols

### 3.1 Single Sign-On (SSO)

**SSO** lets a user **log in once at a central Identity Provider (IdP)** and then access many applications without logging in again. **Federation** extends that trust across organizations, for example "Log in with Google", or a company's Okta signing employees in to Salesforce.

**Roles**

| Role | Also called | Job |
|---|---|---|
| **Identity Provider (IdP)** | OpenID Provider (OP) | Authenticates the user and issues identity assertions or tokens. Examples: Okta, Microsoft Entra ID (Azure AD), Google, Keycloak, Auth0 |
| **Service Provider (SP)** | Relying Party (RP), Client | The app the user wants to use. It trusts the IdP |
| **Authorization Server** | (often the same product as the IdP) | Issues **access tokens** for APIs (OAuth 2.0) |
| **Resource Server** | API | Validates access tokens and serves data |

**How SSO works**
1. The user opens **App A**, has no session there, and is redirected to the **IdP**.
2. The user logs in at the IdP, which sets its **own session cookie** on the IdP's domain.
3. The IdP redirects back to App A with an **assertion or token** (a SAML assertion or an OIDC ID token). App A validates it and creates a local session.
4. The user opens **App B** and is redirected to the IdP. The IdP sees its existing session cookie and **skips the login**, sending a token straight back.
5. The user is now logged in to App B without typing anything.

**Logout:** single logout (SLO) is hard. Each app has its own local session, so the IdP must notify every app, through SAML SLO or OIDC front-channel or back-channel logout. Otherwise sessions stay alive until they time out.

**Pros:** one set of credentials, central MFA and policy, instant de-provisioning, fewer passwords to phish.
**Cons:** the IdP is a single point of failure, and one compromised IdP account exposes every app.

### 3.2 Authorization Server vs Identity Provider

| | Authorization Server | Identity Provider |
|---|---|---|
| Concern | **Authorization**: what the client may access | **Authentication**: who the user is |
| Issues | **Access tokens** (and refresh tokens) | **ID tokens** or SAML assertions |
| Protocol | OAuth 2.0 | OIDC, SAML |
| Endpoints | `/authorize`, `/token` | `/authorize`, `/userinfo`, JWKS |
| Example | Lets an app call the Google Drive API | Proves "this is alice@gmail.com" |

In practice one product (Google, Okta, Auth0, Keycloak, Cognito) usually plays **both roles**.

### 3.3 OAuth 2.0: delegated authorization

**OAuth 2.0 is an authorization framework, not an authentication protocol.** It lets a user grant an app **limited access** (scopes) to their resources **without sharing their password**. For example, a calendar app can read your Google Calendar.

**Roles**
- **Resource Owner:** the user who owns the data.
- **Client:** the app requesting access.
- **Authorization Server:** authenticates the user, obtains consent, and issues tokens. It has an authorization endpoint (login and consent) and a token endpoint (token exchange).
- **Resource Server:** the API that validates the access token.

**Key concepts**
- **Access token:** a short-lived credential used to call APIs, often a JWT. Its format isn't fixed.
- **Refresh token:** a long-lived credential used to get new access tokens without logging in again.
- **Scopes:** the permissions requested, such as `calendar.read`. They are shown on the consent screen, and the resource server defines them.

**Grant types (flows)**

| Grant | Use when | Status |
|---|---|---|
| **Authorization Code + PKCE** | Web, SPA or mobile apps acting for a user | ✅ Recommended for all user-facing apps |
| **Client Credentials** | Machine-to-machine; no user involved | ✅ |
| **Device Code** | Devices without a browser (TV, CLI) | ✅ |
| **Refresh Token** | Renewing an access token | ✅ |
| Implicit | Old SPAs (token returned in the URL) | ❌ Deprecated |
| Resource Owner Password | The app collects the password | ❌ Deprecated |

**Authorization Code + PKCE flow**
```
1. App generates code_verifier (random) and code_challenge = SHA256(code_verifier)
2. App ──redirect──► AuthServer /authorize?response_type=code&client_id=…&scope=…&redirect_uri=…&state=…&code_challenge=…
3. User logs in and approves the scopes
4. AuthServer ──redirect──► App redirect_uri?code=XYZ&state=…        (short-lived, one-time code)
5. App (back channel) ── POST /token {code, code_verifier, client_id[, client_secret]} ──► AuthServer
6. AuthServer checks SHA256(code_verifier) == code_challenge, then returns {access_token, refresh_token, expires_in}
7. App ── GET /api (Authorization: Bearer access_token) ──► Resource Server
```
- `state` prevents CSRF on the redirect.
- **PKCE** stops an attacker who intercepts the code from using it, because they don't have the `code_verifier`.
- Tokens come over the **back channel** (server to server), never in the browser URL.

### 3.4 OpenID Connect (OIDC): authentication on top of OAuth 2.0

OAuth tells an app *what it may access* but not *who the user is*. **OIDC adds an identity layer.** The same Authorization Code flow, run with `scope=openid`, also returns an **ID token**.

- **ID token:** a **JWT** about the user, meant for the **client app**. Its claims include `sub`, `iss`, `aud` (the client ID), `exp`, `iat`, `nonce`, `email` and `name`.
- **UserInfo endpoint:** returns more profile claims when called with the access token.
- **Standard scopes:** `openid` (required), `profile`, `email`, `address`, `phone`.
- **Discovery:** `/.well-known/openid-configuration` lists the provider's endpoints and its JWKS URL.
- **`nonce`:** binds the ID token to the login request, which prevents replay.

**ID token vs access token** (this replaces the old "JWT in Authentication vs Authorization" section)

| | ID Token (OIDC) | Access Token (OAuth 2.0) |
|---|---|---|
| Purpose | Proves **who the user is** (authentication) | Grants **access to APIs** (authorization) |
| Audience | The **client app** | The **resource server (API)** |
| Format | Always a JWT | Opaque string or JWT |
| Contents | `sub`, `email`, `name`, `nonce` | `scope`, roles, `sub` |
| Send to APIs? | ❌ Never | ✅ Yes |

### 3.5 SAML 2.0: enterprise SSO

**SAML (Security Assertion Markup Language)** is an **XML-based** standard in which the **IdP** sends the **SP** a digitally signed **assertion** stating who the user is, plus their attributes and roles. It is the dominant SSO protocol for enterprise and legacy apps such as Salesforce, Workday and AWS console federation.

- **Assertion:** an XML document signed with the IdP's private key. The SP verifies it with the IdP's certificate. It contains the authentication statement, user attributes (email, groups) and conditions (audience, validity window).
- **Metadata:** an XML file the IdP and SP exchange once, containing entity IDs, endpoints and certificates, to set up trust.
- **Bindings:** HTTP-Redirect for the request, and HTTP-POST (an auto-submitting form through the browser) for the response.

**SP-initiated flow**
```
1. User ──► SP (app). No session, so the SP builds an AuthnRequest
2. SP ──redirect──► IdP with the AuthnRequest
3. User authenticates at the IdP (or already has an IdP session, which is the SSO case)
4. IdP ──browser POST──► SP's ACS URL (Assertion Consumer Service) with the signed SAMLResponse
5. SP verifies the signature, audience, timestamps and InResponseTo, then creates a local session
```
An **IdP-initiated** flow also exists, where the user clicks an app tile in the Okta dashboard. It skips step 1–2 and is more exposed to replay attacks.

### 3.6 Protocol Comparison

| | OAuth 2.0 | OIDC | SAML 2.0 |
|---|---|---|---|
| Purpose | **Authorization** (API access) | **Authentication** + SSO | **Authentication** + SSO |
| Token format | Access token (opaque or JWT) | ID token (JWT) + access token | XML assertion |
| Transport | JSON / REST | JSON / REST | XML over browser redirect or POST |
| Best for | Third-party API access, microservices | Modern web, mobile, SPA and social login | Enterprise and legacy web SSO |
| Mobile / SPA friendly | ✅ | ✅ | ❌ (heavy, browser-POST based) |

### 3.7 Other Identity Protocols (quick reference)

| Protocol | What it is |
|---|---|
| **LDAP** | Protocol for querying directories of users and groups, such as Active Directory. Often the user store behind an IdP |
| **Kerberos** | Ticket-based SSO inside a corporate network (Windows domain login). Uses a trusted Key Distribution Center |
| **SCIM** | REST standard for **provisioning** users: automatically creating, updating and deleting accounts in apps when HR or IdP changes happen |
| **WS-Federation** | Older Microsoft XML-based federation protocol, largely replaced by SAML and OIDC |
| **CAS** | Central Authentication Service, a ticket-based web SSO protocol common in universities |
| **RADIUS** | Network access authentication (Wi-Fi, VPN) |

---

## 4. Digital Certificates & PKI

A **digital certificate (X.509)** **binds a public key to an identity** (a domain, organization, person or device), and a trusted **Certificate Authority (CA)** signs it. Certificates underpin HTTPS/TLS, mTLS, code signing, S/MIME email and VPNs.

**Contents of a certificate:** the subject, the subject's public key, the issuer (CA), the validity period, a serial number, extensions (key usage and SANs, i.e. extra domain names) and the **CA's signature**.

**Issuance**
1. The entity generates a key pair and keeps the private key secret.
2. It sends a **CSR (Certificate Signing Request)**, containing the public key and identity details, to a CA.
3. The CA validates the identity and returns a certificate **signed with the CA's private key**.

**Verification (chain of trust):** the client checks the signature chain from **leaf → intermediate → root CA**, where the root is pre-installed in the OS or browser trust store. It also checks the validity dates, that the hostname matches the SAN, and revocation status through **CRL** or **OCSP**.

**HTTPS example**
1. The browser connects to `https://example.com`, and the server sends its certificate chain.
2. The browser validates the chain, dates, hostname and revocation status.
3. The two sides run a key exchange to agree a **symmetric session key**, and all traffic is encrypted with it.

**Types**
- **TLS/SSL:** DV (domain validated), OV (organization validated) and EV (extended validation).
- **Code signing.**
- **Email (S/MIME).**
- **Client certificates (mTLS).**
- **Root and intermediate CA certificates.**

**Best practices**
- Keep private keys in an HSM or KMS.
- Automate renewal, for example with Let's Encrypt or ACME.
- Use short lifetimes.
- Monitor expiry.
- Check revocation.

**Drawbacks**
- PKI is complex to run.
- Renewals are often forgotten and cause outages.
- A compromised CA breaks trust in everything it signed.

---

## 5. Choosing a Method

| Scenario | Use |
|---|---|
| Traditional server-rendered web app | **Session cookie** |
| SPA or mobile app with your own backend | **OIDC** (Auth Code + PKCE), then short-lived **JWT** access token + refresh token |
| "Log in with Google / GitHub" | **OIDC** |
| Enterprise employee SSO to SaaS apps | **SAML** or **OIDC** via an IdP (Okta, Entra ID), plus **SCIM** for provisioning |
| Third-party app accessing user data | **OAuth 2.0** (Authorization Code + PKCE) |
| Service-to-service inside your platform | **OAuth Client Credentials** or **mTLS** |
| Public developer API, usage billing | **API keys** |
| Highest-security user login | **Passkeys (WebAuthn)** + MFA |

---

## Links
- OAuth 2.0 & OIDC: https://www.youtube.com/watch?v=VZH_lGxqFYU · https://www.youtube.com/watch?v=ZDuRmhLSLOY
- Digital Signature: https://www.youtube.com/watch?v=TmA2QWSLSPg&t=2s
- Digital Certificate: https://www.youtube.com/watch?v=UbMlPIgzTxc
- PKI (Public Key Infrastructure): https://www.youtube.com/watch?v=0ctat6RBrFo
