package com.sorald;

import java.util.Optional;

public class C299419 {

    private static <T extends Number> Optional<T> increaseBalance(T amount) {
        if (amount instanceof Integer) {
            return Optional.of((Integer) amount + 10);
        } else if (amount instanceof Double) {
            return Optional.of((Double) amount + 10);
        } else {
            // do nothing
            return Optional.empty();
        }
    }

}