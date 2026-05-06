

    package com.sorald;


    class A {}
    class C extends A {}
    class B extends C {}

    public class ComingThru {
        static String s = "-";
        public static void main(String...a) {
            A[] aa = new A[2];
            B[] ba = new B[2];
            sifter();
            sifter(aa,ba);
            System.out.println(s);
        }

        static void sifter(A[]... a2) {
            s += "1";
        }

        static void sifter(C[]... c2) {
            s += "4";
        }

        static void sifter(B[]... b1) {
            s += "2";
        }   
    }


