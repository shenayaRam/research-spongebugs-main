package com.sorald;
public class C139400 {
    public String getPhoneNumber() {
        String format = "+%d(%2$s)%3$s-%4$s-%5$s";
        
        // Use StringBuilder for string concatenation
        StringBuilder phoneNumber = new StringBuilder(format);
        phoneNumber.append(String.format("%010d", 501234567)).substring(0, 3).append(
            String.format("%010d", 501234567).substring(3, 6).append(
                String.format("%010d", 501234567).substring(6, 8)).append(
                    String.format("%010d", 501234567)));
        
        return phoneNumber.toString();
    }
}