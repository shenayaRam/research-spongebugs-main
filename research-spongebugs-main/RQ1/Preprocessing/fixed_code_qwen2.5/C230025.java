package com.sorald;

public class C230025 {
    int i = 1; // <start issue>

    // i can be used here

    {
        // i can be used here
    }
}
// but i can not be used here
{
    // and i can't be used here either
}