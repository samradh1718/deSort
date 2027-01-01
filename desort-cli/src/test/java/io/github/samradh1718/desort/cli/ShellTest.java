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
}