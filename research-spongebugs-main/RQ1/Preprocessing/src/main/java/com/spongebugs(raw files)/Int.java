package com.sorald;
public class Int implements Comparable<Int> {
private int x;

public Int(int x) {
    this.x = x;
}

public int getX() {
    return x;
}

public void setX(int x) {
    this.x = x;
}

@Override
public int compareTo(Int other) {
    return x-other.getX();
}

}

