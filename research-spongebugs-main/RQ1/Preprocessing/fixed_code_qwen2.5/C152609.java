package com.sorald;

class C152609 {
    private C152609() {}

    public static void drawNumbers() {
        for (int line = 1; line <= 2; line++) {
            for (int i = 1; i <= 10; i++) {
                for (int j = 1; j <= 2; j++) {
                    System.out.print(i % 10);
                }
            }
        }
    }
}


This is the corrected version of the Java code. It includes a private constructor, which is not needed and can be removed. The rest of the code remains unchanged.