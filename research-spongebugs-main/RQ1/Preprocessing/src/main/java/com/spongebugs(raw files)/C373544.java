package com.sorald;
public class C373544{
public boolean isSquare(double zahl){
    double m=Math.sqrt(zahl);
    double n=(int)Math.sqrt(zahl);
    if(m==n)
        return true;
    else 
        return false;   
}

}
