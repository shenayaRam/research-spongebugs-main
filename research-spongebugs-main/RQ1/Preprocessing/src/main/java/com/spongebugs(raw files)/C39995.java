package com.sorald;
public class C39995{
public static boolean inList(double number, double[] list){
    for (double i : list)
        {
            if (i == number){
                return false;
            }
    }
    return true;
}

}
