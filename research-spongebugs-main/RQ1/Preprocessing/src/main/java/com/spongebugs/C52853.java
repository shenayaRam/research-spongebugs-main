package com.sorald;
public class C52853{
static char convert(char c){
    int n = c;
    n = n - 70; // Adjust for capital F
    n = n * -1; // So earlier letters become larger numbers
    n += 48; // Adjust back to zero
    return (char)n;
}

}
