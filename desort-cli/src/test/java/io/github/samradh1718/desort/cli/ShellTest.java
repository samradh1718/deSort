package io.github.samradh1718.desort.cli;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShellTest{
    @Test
    void shouldDesiplayPromptAndReadCommand() throws IOException{

        //Arrange
        StringReader input =new StringReader(".help\n");
        StringWriter captured=new StringWriter();

        Shell shell=new Shell(
            input,
            new BufferedWriter(captured)
        );

        //Act
        String command=shell.readCommand();

        //assert
        assertEquals("desort> ",captured.toString());
        assertEquals(".help",command);
    }

    @Test
    void shouldRepeatPromptAndStopOnExit() throws IOException{

        //arrange
        StringReader input=new StringReader(
            "\n.exit\nignored\n"
        );

        StringWriter captured=new StringWriter();

        Shell shell=new Shell(input,captured);

        //act
        shell.run();

        //assert

        String expected="desort> desort> Goodbye!" + System.lineSeparator();

        assertEquals(expected,captured.toString());
    }

    @Test

    void ShouldDisplayVersionAndContinueRunning() throws IOException{

        //arrange
        StringReader input=new StringReader(".version\n.exit\n");
        StringWriter captured=new StringWriter();

        Shell shell=new Shell(input,captured);

        //act
        shell.run();

        //asert
        String nl=System.lineSeparator();

        String expected="desort> " + Shell.VERSION +nl + "desort> Goodbye!" + nl;

        assertEquals(expected,captured.toString());
    }

    @Test
    void shouldDisplayHelpAndContinueRunning() throws IOException{
        StringReader input=new StringReader(
            ".help\n.version\n.exit\n"
        );

        StringWriter captured=new StringWriter();
        Shell shell =new Shell(input,captured);

        //act
        shell.run();

        //assert

        String nl = System.lineSeparator();

        String expected = "desort> Available commands" + nl
            + ".help     Show available commands" + nl
            + ".version  Show the deSort version" + nl
            + ".exit     Exit deSort" + nl
            + "desort> " + Shell.VERSION + nl
            + "desort> Goodbye!" + nl;

         assertEquals(expected, captured.toString());
    }
    @Test
void shouldHandleCommandsWithSurroundingWhitespace()
        throws IOException {

    // Arrange
    StringReader input = new StringReader(
            "   .version   \n   .exit   \nignored\n"
    );

    StringWriter captured = new StringWriter();

    Shell shell = new Shell(input, captured);

    // Act
    shell.run();

    // Assert
    String nl = System.lineSeparator();

    String expected = "desort> " + Shell.VERSION + nl
            + "desort> Goodbye!" + nl;

    assertEquals(expected, captured.toString());
}

@Test
void shouldHandleUnknownCommand() throws IOException {

    // Arrange
    StringReader input = new StringReader(
            ".unknown\n.exit\n"
    );

    StringWriter captured = new StringWriter();

    Shell shell = new Shell(input, captured);

    // Act
    shell.run();

    // Assert
    String nl = System.lineSeparator();

    String expected =
            "desort> Unknown command. Type .help for available commands."
            + nl
            + "desort> Goodbye!"
            + nl;

    assertEquals(expected, captured.toString());
}

@Test
void shouldDisplaySqlPlaceholder() throws IOException {

    // Arrange
    StringReader input = new StringReader(
            "SELECT * FROM students;\n.exit\n"
    );

    StringWriter captured = new StringWriter();

    Shell shell = new Shell(input, captured);

    // Act
    shell.run();

    // Assert
    String nl = System.lineSeparator();

    String expected =
            "desort> SQL execution is not implemented yet."
            + nl
            + "desort> Goodbye!"
            + nl;

    assertEquals(expected, captured.toString());
}
}