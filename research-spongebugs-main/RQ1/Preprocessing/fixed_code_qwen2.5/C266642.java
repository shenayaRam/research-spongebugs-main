package com.sorald;
import java.util.HashMap;
import java.util.Map;

class C266642 {
    private static final Map<String, Object> properties = new HashMap<>();
    private static final int NAVN_LENGTH = 10; // Example property length

    public String getNavn() {
        return properties.getOrDefault("navn", "Default Navn");
    }

    public void setNavn(String navn) {
        if (navn == null || navn.length() > NAVN_LENGTH) {
            throw new IllegalArgumentException("Invalid navn length: " + navn);
        }
        properties.put("navn", navn);
    }

    public String getBosted() {
        return properties.getOrDefault("bosted", "Default Bosted");
    }

    public void setBosted(String bosted) {
        if (bosted == null || bosted.length() > NAVN_LENGTH) {
            throw new IllegalArgumentException("Invalid bosted length: " + bosted);
        }
        properties.put("bosted", bosted);
    }

    public static void main(String[] args) {
        C266642 c = new C266642();
        System.out.println(c.getNavn());
        c.setNavn("Updated Navn");
        System.out.println(c.getBosted());
    }
}