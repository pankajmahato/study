package com.shivam151990.pair_programming.sales_report;

import java.io.BufferedReader;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

public class PracticeConcepts {

    public static int give() {
        return 2;
    }

    public static void main(String[] args) throws URISyntaxException {
//        fileOp();
        CompletableFuture<Integer> cf = CompletableFuture.supplyAsync(PracticeConcepts::give);
        cf.thenAccept(System.out::println);
    }

    private static void fileOp() throws URISyntaxException {
        URL resource = PracticeConcepts.class.getClassLoader().getResource("data/sales_sample.csv");
        assert resource != null;

        // Read Path
        Path path = Path.of(resource.toURI());

        System.out.println("-------------------------------------------------");
        System.out.println("PRINT ALL LINES BY READING IN MEM ONCE");
        System.out.println("-------------------------------------------------");
        try {
            // Read All lines at once
            List<String> strings = Files.readAllLines(path);
            for (String s: strings) {
                System.out.println(s);
            }

        } catch (IOException ex) {
            throw new RuntimeException("File Issue ", ex);
        }

        System.out.println("-------------------------------------------------");
        System.out.println("PRINT USING BUFFERED READER");
        System.out.println("-------------------------------------------------");

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = null;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException ex) {
            throw new RuntimeException("Read Issue ", ex);
        }

        System.out.println("-------------------------------------------------");
        System.out.println("PRINT USING LAZY STREAM - TODO");
        System.out.println("-------------------------------------------------");
        try(Stream<String> lines = Files.lines(path)) {
            // TODO - Implement
        } catch (IOException ex) {
            throw new RuntimeException("Read Issue ", ex);
        }
    }
}
