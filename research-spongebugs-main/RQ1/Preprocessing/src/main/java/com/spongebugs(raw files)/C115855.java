package com.sorald;
public class C115855{
public double foo(Double a, Double b) {
    return (a != null && a.equals(b)) ? 0 : (a != null && b != null) ? b - a : 999999;
}

}
