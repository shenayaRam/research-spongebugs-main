package com.sorald;
// I say all motor vehicles should look like that :
abstract class MotorVehicle2 {

    int fuel;

    // they ALL have fuel, so why let others implement that ?
    // let's make it for everybody
    int getFuel() {
        return this.fuel;
    }

    // that can be very different, force them to provide their
    // implementation
    abstract void run();

}

// my team mate complies and write vehicle looking that way
class Car2 extends MotorVehicle2 {
    void run() {
        System.out.println("Wrroooooooom");
    }
}

