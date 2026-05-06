package com.sorald;
public class C42849{
public boolean validRole(String role) {
    return "MANAGER".equalsIgnoreCase(role) || 
           "DEVELOPER".equalsIgnoreCase(role) || 
           "QA".equalsIgnoreCase(role);
}

}
