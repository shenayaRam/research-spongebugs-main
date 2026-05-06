package com.sorald;
public class Boot implements Comparable<Boot> {

    int size;

    public Boot(int size) {
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    @Override
    public int compareTo(Boot boot) {
        if (boot.getSize() > size) {
            return -1;
        } else if (boot.size == size){
            return 0;
        } else {
            return 1;
        }
    }

}

