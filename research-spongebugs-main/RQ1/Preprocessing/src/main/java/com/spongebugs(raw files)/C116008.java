package com.sorald;
public class C116008{
public boolean argsNotNull(Object ... objs) {
    boolean b = true;
    for(Object o : objs) {
        if(o == null) {
            b = false;
            break;
        }
    }
    return b;
}

}
