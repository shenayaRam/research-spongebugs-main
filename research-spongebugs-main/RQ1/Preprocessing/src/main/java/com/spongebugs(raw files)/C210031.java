package com.sorald;
public class C210031{
private static Exception myStaticException = new Exception();

private static Exception foo() {
    try {
        throw myStaticException;
    } catch (Exception e) {
        return e;
    }
}

}
