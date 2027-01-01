package io.github.samradh1718.desort.cli;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShellShutdownTest {

    @Test
    void shouldExitNormallyAtEof() throws IOException {
        StringWriter captured = new StringWriter();
        Shell shell = new Shell(new StringReader(""), captured);

        shell.run();

        assertEquals("desort> Goodbye!" + System.lineSeparator(),
                captured.toString());
    }

    @Test
    void shouldPropagateInputFailure() {
        StringReader input = new StringReader("");
        input.close();

        StringWriter captured = new StringWriter();
        Shell shell = new Shell(input, captured);

        assertThrows(IOException.class, shell::run);
        assertEquals("desort> ", captured.toString());
    }

    @Test
    void shouldStopBeforeReadingIfPromptFails() throws IOException {
        StringReader input = new StringReader(".exit\n");

        Writer output = Writer.nullWriter();
        output.close();

        Shell shell = new Shell(input, output);

        IOException error = assertThrows(
                IOException.class, shell::run
        );

        assertEquals("Cannot write shell output.",
                error.getMessage());

        assertEquals((int) '.', input.read());
    }

    @Test
    void shouldReportFailureWhilePrintingGoodbye() {
        StringWriter captured = new StringWriter();

        PrintWriter output = new PrintWriter(captured) {
            @Override
            public void println(String text) {
                setError();
            }
        };

        Shell shell = new Shell(
                new StringReader(".exit\n"),
                output
        );

        IOException error = assertThrows(
                IOException.class, shell::run
        );

        assertEquals("Cannot write shell output.",
                error.getMessage());

        assertEquals("desort> ", captured.toString());
    }
}