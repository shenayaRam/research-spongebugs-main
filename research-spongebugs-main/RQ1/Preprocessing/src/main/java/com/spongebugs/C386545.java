package com.sorald;
public class C386545{
public double[] myMethod(double vAlfa, double vBeta, double wAlfa, double wBeta) {
    double[] answers = new double[2];
    try {
        answers[0] =  (-(Math.sqrt((-vBeta) / vAlfa))) + vAlfa;
        answers[1] =  (Math.sqrt((-wBeta)/wAlfa)) + wAlfa;
    } catch (Exception e) {
        System.out.println("No values");
    }
    return answers;
}

}
