package com.sorald;

public class C341591 {

private static boolean isPrimitiveWrapper(Object obj) {
    if (obj == null) {
        return false;
    } else {
        String cls = obj.getClass().getName();
        cls = cls.replaceAll(";", "");
        return cls.matches("\\[*L?java\\.lang\\.Integer");
    }
}

}