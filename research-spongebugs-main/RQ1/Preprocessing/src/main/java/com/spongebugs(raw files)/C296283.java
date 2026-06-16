package com.sorald;
public class C296283{
private Runnable target;

public void run() {
    if (target != null) {
        target.run();
    }
}

}
