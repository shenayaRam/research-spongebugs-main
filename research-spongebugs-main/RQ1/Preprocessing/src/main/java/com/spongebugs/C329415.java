package com.sorald;
public class C329415{
public int bunnyEars(int bunnies) {
    int count=0;
    if (bunnies >=1) {
        count = count + 2;
        bunnyEars(bunnies -1);
    }

    return count ;
}

}
