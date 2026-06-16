package com.sorald;
public class C267438{
public enum ClickerCounter {
HANDLER;

private int _count = 0;

public void increase(int amount) {
    _count += amount;
}

public int getCount() {
    return _count;
}

}

}
