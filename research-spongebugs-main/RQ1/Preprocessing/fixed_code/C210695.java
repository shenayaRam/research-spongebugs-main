package com.sorald;

public class C210695 {
    public static void main(String argv[]) {
        try {
            Process p = Runtime.getRuntime().exec("ruby script.rb");
            p.waitFor();
            System.out.println(p.exitValue());
        } catch (Exception err) {
            // <end issue>
            err.printStackTrace();
        }
    }
}