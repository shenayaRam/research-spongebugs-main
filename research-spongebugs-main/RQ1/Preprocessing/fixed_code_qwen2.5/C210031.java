package com.sorald;

public class C210031 {
    // <start issue>
    private static Exception myStaticException = new Exception();
    // <end issue>

    private static Exception foo() {
        try {
            throw myStaticException;
        } catch (Exception e) {
            return e;
        }
    }

}