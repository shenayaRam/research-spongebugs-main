package com.sorald;
import java.lang.management.ManagementFactory;

public class CmdLine {
    public static void main(String... args) {
        System.out.println(ManagementFactory.getRuntimeMXBean().getInputArguments());
    }
}

