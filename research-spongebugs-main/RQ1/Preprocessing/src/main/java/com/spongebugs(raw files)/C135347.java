package com.sorald;
public class C135347{
public String someMethod(int x,char y) {
    StringBuilder buff = new StringBuilder();
    return someMethod( x, y, buff );
}

public String someMethod(int x,char y, StringBuilder buff) {
    if (x == 0) return buff.toString();
    else {
        buff.append( y );
        return someMethod( x, y, buff );
    }
}

}
