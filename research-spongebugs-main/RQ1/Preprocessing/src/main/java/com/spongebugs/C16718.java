package com.sorald;
import java.io.*;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

class passwordTester
{
    public static void main (String[] args) throws java.lang.Exception
    {
        String username="johnwatson@221bakerstreet.com";
        String password = "youcantmakethisup";
        String input = username + "\n" + password;
        System.out.println("testing " + input);
        Pattern p = Pattern.compile("(?=(...).*\\n.*\\1)");
        Matcher m = p.matcher(input);
        if(m.find()) {
          System.out.println("the three character sequence '" + input.substring(m.start(), m.start()+3)+ "' was repeated");
        }
        else System.out.println("the password is good");
    }
}

