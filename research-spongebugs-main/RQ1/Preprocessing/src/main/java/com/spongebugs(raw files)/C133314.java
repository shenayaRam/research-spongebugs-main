package com.sorald;
public class C133314{
public void run() {

    synchronized (this) {
        for (int i = 5; i > 0; i--) {
            System.out.print("Thread Name :" + Thread.currentThread().getName() + i+"\n");
        }
    }
}

}
