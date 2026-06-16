package com.sorald;
public class C289969{
static int length(String p){ 
    if (p == null) return 0;
    int count = 0;
    for (char ch : p.toCharArray()) {
        count++;
    }
    return count;
}

}
