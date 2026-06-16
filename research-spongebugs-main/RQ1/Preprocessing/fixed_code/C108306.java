package com.sorald;

public class C108306{
    private C108306(String name) {
        System.out.println("Constructor called with name: " + name);
    }

    public static void printCurrentFileAndLine() {
        final StackTraceElement[] ste = Thread.currentThread().getStackTrace();
            if (ste[i].getMethodName().equals("printCurrentFileAndLine")) {
                System.out.println("I just hit file@line: "+ste[i+1].getFileName() +'@'+ ste[i+1].getLineNumber() );
                break;
            }
    }

    public static void main(String[] args) {
        C108306 c = new C108306("exampleClass");
        printCurrentFileAndLine();
    }
}