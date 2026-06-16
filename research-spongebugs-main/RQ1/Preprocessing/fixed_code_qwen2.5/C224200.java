package com.sorald;

public class C224200 {
    // <end issue>

    private static boolean authenticate(String password)
    {
        // The password should be at least six characters long.
        // The password should contain at least one letter.
        // The password should have at least one digit.
        if ((password.length() >= 6) &&
                (password.length() <= 10) &&
                (password.matches("^(?:.*[a-z].*)(?:.*[0-9].*)$")))
            return true;
        else
            return false;
    }
}