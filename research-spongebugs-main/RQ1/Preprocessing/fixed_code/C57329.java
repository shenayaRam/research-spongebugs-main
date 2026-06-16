<code>
    long millis = minutes * 60 * 1000;
</code>

To fix these issues, you need to change the type of `millis` from `int` to `long`. This is because you are multiplying an integer by a constant (60 * 1000), and the result will be an `int`, which cannot be converted to a `long`.

Here's the corrected code:


package com.sorald;
public class C57329 {
    int minutes = 42;

    long millis = minutes * 60 * 1000;
}


In this corrected version, `millis` is cast to `long`, allowing you to perform the multiplication as intended.