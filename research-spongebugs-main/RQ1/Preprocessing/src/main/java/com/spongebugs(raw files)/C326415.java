package com.sorald;
public class C326415{
private static int getInt(Object obj) {
    if (obj instanceof String) {
        return Integer.parseInt((String) obj);
    } else if(obj instanceof Integer){
        return (Integer) obj;
    } else{
        return 0; // or else whatever you want
    }
}

}
