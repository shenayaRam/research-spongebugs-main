package com.sorald;

private C178253() {}

public class C178253 {
    // <end issue>

    public static enum ExampleEnum {
        A {
            @Override
            public Integer returnA () {
                return 42;
            }
        },
        B {
            @Override
            public String returnB () {
                return "Foo";
            }
        }

        public Integer returnA () {
            return null;
        }

        public String returnB () {
            return null;
        }
    }
}