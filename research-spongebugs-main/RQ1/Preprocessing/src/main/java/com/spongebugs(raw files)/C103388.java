package com.sorald;
public class C103388{
public static long countUniqueCharacters(String input) {
    return input.chars()
            .distinct()
            .count();
}

}
