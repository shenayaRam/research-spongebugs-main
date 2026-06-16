package com.sorald;
public class C285456{
public static final String SAMPLE_TEXT = "This is a sample code line 1.\nThis is a sample code line 2.\r\n\nWarm Regards,\r\nSomeUser.";

public static void main (String[] args) throws java.lang.Exception {
    String[] lines = SAMPLE_TEXT.split("\\r?\\n"); // catches Windows newlines (\r) as well)
    for (int i = 0; i < lines.length - 3; i++) {   // lines.length - 3 to discard the last 3 lines
        System.out.println(lines[i]);
    }
}

}
