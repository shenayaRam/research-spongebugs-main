package com.sorald;
public class Kinematics {

    private double x;
    private double v;
    private double a;
    private double time;

    public Kinematics(double x, double v, double a, double time) {
        this.x = x;
        this.v = v;
        this.a = a;
        this.time = time;
    }


    public static Kinematics VERLET(int i, double[] x, double[] v, double[] a,double[] time, double const0, double gamma, double A_o, double dt) {
        //do whatever functionality it has to be done
        //assuming i is defined and is the ith element of the arrays
        return new Kinematics(x[i], v[i], a[i], time[i]);       
    }

}

