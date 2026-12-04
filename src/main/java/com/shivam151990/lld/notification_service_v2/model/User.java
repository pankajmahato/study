package com.shivam151990.lld.notification_service_v2.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@AllArgsConstructor
@EqualsAndHashCode(of = "userId")
public class User {
    private String userId;
    private String userName;
}
