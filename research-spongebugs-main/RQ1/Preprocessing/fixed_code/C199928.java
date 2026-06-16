package com.sorald;

public class C199928 {

    public C199928(String message) {
        this.message = message;
    }
}

markdown
package com.sorald;

import java.util.function.Function;

public class C199928 {
    private final String message;

    public C199928(String message) {
        this.message = message;
    }

    static Function<String, String> getFunction() {
        return (input) -> {
            return input.toUpperCase();
        };
    }
}