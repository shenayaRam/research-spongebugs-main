package com.sorald;

import java.util.Optional;

class C193085 {

    public static void main(String[] args) {
        System.out.println("Should play: " + shouldPlay);
        Optional.of(shouldPlay).ifPresent(System.out::println);
    }
}