package com.sorald;
public class C354183{
public static void main(String[] args) {
    String str = "ab57cdZZ78efghZZ7ij@klmZZ78noCODpqrZZ78stuvw27z@xyzZZ78";
    for (String s : str.split("ZZ78"))
        System.out.println(s);
}

}
