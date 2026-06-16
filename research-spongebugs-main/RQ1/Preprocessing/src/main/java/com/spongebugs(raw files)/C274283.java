package com.sorald;
public class C274283{
enum MyEnum {
    FOO {
        @Override
        public String toString() {
            return "Foo";
        }
    },
    BAR{
        public String toString() {
            return "baR";
        }
    };
}

}
