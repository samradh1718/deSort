package io.github.samradh1718.desort.cli;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ShellSessionTest {

    private static final String NL = System.lineSeparator();
    private static final String PROMPT = "desort> ";
    private static final String VERSION_LINE = PROMPT + Shell.VERSION + NL;
    private static final String GOODBYE = PROMPT + "Goodbye!" + NL;

    private String runSession(String input) throws IOException {
        StringWriter captured = new StringWriter();
        Shell shell = new Shell(new StringReader(input), captured);
        shell.run();
        return captured.toString();
    }

    @Test
    void shouldKeepRunningAfterMistypedExitCommands() throws IOException {
        String actual = runSession(".exitnow\n,exit\n.version\n.exit\n");

        String expected =
                PROMPT + "Unknown command. Type .help for available commands." + NL
                + PROMPT + "SQL execution is not implemented yet." + NL
                + VERSION_LINE
                + GOODBYE;

        assertEquals(expected, actual);
    }

    @Test
    void shouldIgnoreLinesContainingOnlySpacesOrTabs() throws IOException {
        String actual = runSession("   \n\t\n.version\n.exit\n");

        assertEquals(PROMPT + PROMPT + VERSION_LINE + GOODBYE, actual);
    }

    @Test
    void shouldAcceptWindowsLineEndings() throws IOException {
        String actual = runSession(".version\r\n.exit\r\n");

        assertEquals(VERSION_LINE + GOODBYE, actual);
    }

    @Test
    void shouldProcessFinalCommandWithoutNewline() throws IOException {
        String actual = runSession(".version");

        assertEquals(VERSION_LINE + GOODBYE, actual);
    }

    @Test
    void shouldPreserveUnicodeAndSpacesWhenReading() throws IOException {
        String line = "  SELECT '₹500', 'भारत';  ";
        Shell shell = new Shell(new StringReader(line), new StringWriter());

        assertEquals(line, shell.readCommand());
    }

    @Test
    void shouldReadLongLineWithoutLosingNextCommand() throws IOException {
        String line = "x".repeat(20_000);
        StringReader input = new StringReader(line + "\n.exit\n");
        Shell shell = new Shell(input, new StringWriter());

        assertEquals(line, shell.readCommand());
        assertEquals(".exit", shell.readCommand());
    }
}