package com.sorald;
public class C42849 {
    public boolean validRole(String role) {
        return role.equalsIgnoreCase("MANAGER") || 
               role.equalsIgnoreCase("DEVELOPER") || 
               role.equalsIgnoreCase("QA");
    }
}