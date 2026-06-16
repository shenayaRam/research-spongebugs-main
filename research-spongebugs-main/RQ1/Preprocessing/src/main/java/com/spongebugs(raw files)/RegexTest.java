package com.sorald;


import java.util.regex.Pattern;

public class RegexTest {
    public static void main(String[] args) {
        String s = "TweetJSONObject\r\n09/19/14TweetJSONObject";
        String[] parts = s.split(Pattern.quote("\r\n09/19/14"));
        System.out.println(parts[0] + " --- " + parts[1]);
    }
}

//Output: TweetJSONObject --- TweetJSONObject

