package com.sorald;
public class C246689{
static <T extends Number & Comparable<T>> int compare(T a, T b) {
    return a.compareTo(b);
}

}
