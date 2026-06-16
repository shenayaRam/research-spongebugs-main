package com.sorald;
public class C394867{
public boolean grayCheck(int x, int y) {
       int z = x^y;
       return (z&z-1)==0;
}

}
