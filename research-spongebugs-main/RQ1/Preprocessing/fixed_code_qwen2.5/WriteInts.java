package com.sorald;
import java.io.*;

public class WriteInts {
    public static void main(String[] args) throws IOException {
            for (int i = 0; i < 100; i++) {
                output.writeInt(i);
                System.out.println(i);
            }
        }

        output.close();
    }
}