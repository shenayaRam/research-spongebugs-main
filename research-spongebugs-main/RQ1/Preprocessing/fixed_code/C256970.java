package com.sorald;

import java.util.regex.*;

public class C256970 {
    private String passwordToValidate;

    public C256970(String passwordToValidate) {
        this.passwordToValidate = passwordToValidate;
    }

    // <end issue>

    public static boolean isValid(String passwordToValidate) {
        // Regular expression to validate the password format
        String regex = "^(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&*!?])[A-Za-z0-9@$%^&*!?]{8,25}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(passwordToValidate);

        return matcher.find();
    }
}