package io.github.samradh1718.desort.cli;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;

public final class Shell {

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

    public void run() throws IOException{

        while(true){
            String command=readCommand();

            if(command==null || command.strip().equals(".exit")){
                output.println("Goodbye!");
                return;
            }

            if(command.isBlank()){
                continue;
            }

            output.println("Received: "+command);
        }
    }
}