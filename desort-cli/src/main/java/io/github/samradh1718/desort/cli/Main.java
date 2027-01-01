package io.github.samradh1718.desort.cli;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class Main{

    public static String getWelcomeMessage(){
        return "Welcome to deSort";
    }

    public static void main(String[] args) throws IOException{
        System.out.println(getWelcomeMessage());
        System.out.println("version " + Shell.VERSION);

        var input=new InputStreamReader(
            System.in,
            StandardCharsets.UTF_8
        );

        var output=new OutputStreamWriter(
            System.out,
            StandardCharsets.UTF_8
        );

        Shell shell=new Shell(input,output);

        shell.run();
    }
}