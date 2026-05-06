package com.sorald;
class GolfBall {

    //Instantiating as integers
    int distance = 0;
    int minute = 0;
    int second = 0;
    int time = (60 / minute) + second; // To calculate total time into seconds
    double speed = distance / time;  //double as the result will be a decimal

    // methods follow...
}

