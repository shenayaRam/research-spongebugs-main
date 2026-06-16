package com.sorald;
public class C10661{
enum Car {
    Lamborghini(300),
    Seat(200);

    final int topSpeed;

    private Car(int topSpeed) {
        this.topSpeed = topSpeed;
    }
}

}
