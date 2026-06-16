package com.sorald;
public class C71896{
int coldif( int c1, int c2 ) {
    int d = c1 ^ c2;
    return ( d & 0xff ) + ( ( d >>> 8 ) & 0xff ) + ( ( d >>> 16 ) & 0xff );
}

}
