package com.sorald;

import java.util.Map;

class so1 {

    public static void main(String[] args) {
        
        try {
            ProcessBuilder pb = new ProcessBuilder("/home/...sh");
            Map<String, String> env = pb.environment();
            env.put("VAR1", "something");
            Process p = pb.start();    
            p.waitFor();              
            System.out.println("Script executed successfully");
        } catch (Exception e) {
// <end issue>
            e.printStackTrace();
        }

    }
}