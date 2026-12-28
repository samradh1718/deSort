package io.github.samradh1718.desort.cli;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest{

    @Test
    void testWelcomeMessage(){
        String expected="Welcome to deSort";

        String actual=Main.getWelcomeMessage();

        assertEquals(expected,actual);
    }
}