package io.github.samradh1718.desort.cli;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;

public final class Shell {

    static final String VERSION = "0.1.0-SNAPSHOT";

    private final BufferedReader input;
    private final PrintWriter output;

    public Shell(Reader input, Writer output) {
        this.input = new BufferedReader(input);
        this.output = new PrintWriter(output, true);
    }

    void printPrompt() {
        output.print("desort> ");
        output.flush();
    }

    String readCommand() throws IOException {
        printPrompt();
        return input.readLine();
    }

    private void printHelp() {
        output.println("Available commands");
        output.println(".help     Show available commands");
        output.println(".version  Show the deSort version");
        output.println(".exit     Exit deSort");
    }

    public void run() throws IOException {

        while (true) {

            String line = readCommand();

            if (line == null) {
                output.println("Goodbye!");
                return;
            }

            String command = line.strip();

            if (command.isEmpty()) {
                continue;
            }

            switch (command) {

                case ".help" -> printHelp();

                case ".version" -> output.println(VERSION);

                case ".exit" -> {
                    output.println("Goodbye!");
                    return;
                }

                default -> output.println("Received: " + line);
            }
        }
    }
}