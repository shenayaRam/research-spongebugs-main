package com.sorald;
public class C3158{
static char rotate(char c, int distance) {
    assert 32 <= c && c < 127;
    if (distance < 0) distance = distance % (127 - 32) + 127 - 32;
    return (char) ((c + distance - 32) % (127 - 32) + 32);
}

}
