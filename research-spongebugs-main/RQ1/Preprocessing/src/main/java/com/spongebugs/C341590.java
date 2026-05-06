package com.sorald;
public class C341590{
private static boolean isPrimitiveWrapper(Object obj){
    if (obj == null) {
        return false;
    } else {
        String cls = obj.getClass().getCanonicalName();
        return "java.lang.Integer".equals(cls) || 
               cls.startsWith("java.lang.Integer[]");
    }
}

}
