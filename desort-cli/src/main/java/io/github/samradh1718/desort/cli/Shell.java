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

        if (output instanceof PrintWriter writer) {
            this.output = writer;
        } else {
            this.output = new PrintWriter(output, true);
        }
    }

    private void checkOutput() throws IOException {
        if (output.checkError()) {
            throw new IOException("Cannot write shell output.");
        }
    }

    void printPrompt() throws IOException {
        output.print("desort> ");
        checkOutput();
    }

    String readCommand() throws IOException {
        printPrompt();
        return input.readLine();
    }

    private void printGoodbye() throws IOException {
        output.println("Goodbye!");
        checkOutput();
    }

    private void printHelp() {
        output.println("Available commands");
        output.println(".help     Show available commands");
        output.println(".version  Show the deSort version");
        output.println(".exit     Exit deSort");
    }

    private void handleOtherInput(String command) {
        if (command.startsWith(".")) {
            output.println("Unknown command. Type .help for available commands.");
        } else {
            output.println("SQL execution is not implemented yet.");
        }
    }

    public void run() throws IOException {
        while (true) {
            String line = readCommand();

            if (line == null) {
                printGoodbye();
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
                    printGoodbye();
                    return;
                }
                default -> handleOtherInput(command);
            }
        }
    }
}