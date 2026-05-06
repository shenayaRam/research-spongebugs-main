package com.sorald;
public class C18799{
public double price(String odd, double quant, int g) {
    double set = 0;
    if (g == 1) {
        if ("AT413".equals(odd))
            set = 50.03 * quant + set;
        else if ("AT414".equals(odd))
            set = 60.04 * quant + set;
        else if ("AT415".equals(odd))
            set = 147.01 * quant + set;
        else if ("AT416".equals(odd))
            set = 38.00 * quant + set;
        else if ("AT417".equals(odd))
            ;
        {
            set = 13.00 * quant + set;
        }
    } else if (g == 2) {
        if ("AT513".equals(odd))
            set = 50.03 * quant + set;
        else if ("AT514".equals(odd))
            set = 50.00 * quant + set;
        else if ("AT515".equals(odd))
            set = 130.02 * quant + set;
        else if ("AT516".equals(odd))
            set = 25.03 * quant + set;
        else if ("AT517".equals(odd))
            ;
        {
            set = 13.00 * quant + set;
        }
    } else if (g == 3) {
        if ("AT613".equals(odd))
            set = 50.03 * quant + set;
        else if ("AT614".equals(odd))
            set = 86.00 * quant + set;
        else if ("AT615".equals(odd))
            set = 130.00 * quant + set;
        else if ("AT616".equals(odd))
            set = 40.04 * quant + set;
        else if ("AT617".equals(odd))
            ;
        {
            set = 13.00 * quant + set;
        }
    }
    return set;
}

}
