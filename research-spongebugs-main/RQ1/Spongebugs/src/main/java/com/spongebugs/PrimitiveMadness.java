package com.sorald;
public class PrimitiveMadness {

    private static final String BYTE_PRIMITIVE_FIELD = "bytePrimitiveField";

    static byte bytePrimitiveField;
    static Byte byteWrapperField;

    public static void main(String[] args) throws Exception {
        System.out.println("Field type  =     " + PrimitiveMadness.class.getDeclaredField(BYTE_PRIMITIVE_FIELD).getType());
        System.out.println("Is a byte   =     " + (PrimitiveMadness.class.getDeclaredField(BYTE_PRIMITIVE_FIELD).getType() == byte.class));
        System.out.println("Is a primitive? = " + PrimitiveMadness.class.getDeclaredField(BYTE_PRIMITIVE_FIELD).getType().isPrimitive());
        System.out.println("Wrapper field   = " + PrimitiveMadness.class.getDeclaredField("byteWrapperField").getType());
    }

}

