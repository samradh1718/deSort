package io.github.samradh1718.desort.cli;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Main {

    public static String getWelcomeMessage() {
        return "Welcome to deSort";
    }

    public static void main(String[] args) {

        System.out.println(getWelcomeMessage());
        System.out.println("version " + Shell.VERSION);

        var input = new InputStreamReader(
                System.in,
                StandardCharsets.UTF_8
        );

        var output = new PrintWriter(
                System.out,
                true,
                StandardCharsets.UTF_8
        );

        Shell shell = new Shell(input, output);

        try {
            shell.run();
        } catch (IOException e) {
            System.err.println(
                    "deSort: I/O error: " + e.getMessage()
            );

            System.exit(1);
        }
    }
}