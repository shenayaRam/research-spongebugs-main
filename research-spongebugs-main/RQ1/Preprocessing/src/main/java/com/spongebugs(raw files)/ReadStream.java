package com.sorald;


import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.regex.Pattern;

public class ReadStream
{
    public static void main(String[] args)
    {
        Pattern commandPattern = Pattern.compile("s|rl|wl");
        String commands = "srlffwlbb2e2e2e2erlbb";
        Charset utf8 = StandardCharsets.UTF_8;

        try (
            InputStream inputStream = new ByteArrayInputStream(commands.getBytes(utf8));
            Scanner scanner = new Scanner(inputStream, utf8.name());
        ) {
            scanner.useDelimiter(commandPattern);
            while(scanner.hasNext()) {
                String command = scanner.next();
                if (command.isEmpty()){
                    //s
                    System.out.println("s" + command);
                } else if (command.length() == 2) {
                    //rl
                    System.out.println("rl" + command);
                } else if (command.length() == 10) {
                    //wl
                    System.out.println("wl" + command);
                }
            }
        }
        catch (IOException e)
        {
            System.err.println("Error Reading Stream");
        }
    }
}

