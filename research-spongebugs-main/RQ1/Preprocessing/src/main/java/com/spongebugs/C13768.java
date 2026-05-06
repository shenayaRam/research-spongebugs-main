package com.sorald;
class OuterClass {
    private final String text = "I'm the outer class!";

    class NestedClass {
        private final String text = "I'm the nested class!";

        public final String getText() {
            return this.text;  // "I'm the outer class!"
        }

        public final String getOuterClassText() {
            return OuterClass.this.text;  // "I'm the nested class!"
        }
    }
}

