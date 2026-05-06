package com.sorald;
public class C356152{
void make_step(int[] aa, int[] bb, double[] cc) {
    int a = aa[0];
    int b = bb[0];
    double c = cc[0];

    try {
        // all your original code comes here
        a++;
        b += a;
        c *= 1.1;
    } finally {
        aa[0] = a;
        bb[0] = b;
        cc[0] = c;
    }
}

}
