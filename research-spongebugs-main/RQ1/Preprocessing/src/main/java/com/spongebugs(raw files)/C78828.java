package com.sorald;
public class C78828{
static void eatAnException() {
    try {
        throw new RuntimeException("oops");
    } finally {
        return;
    }
}

}
