package com.sorald;
public class C73964{
float round(float f,float prec)
{
    return (float) (Math.floor(f*(1.0f/prec) + 0.5)/(1.0f/prec));
}

}
