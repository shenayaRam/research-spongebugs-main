package com.sorald;
public class C316677{
public static void main(String[] args)
{
            System.out.println((short) 0x1FFF);
    // 0001 1111 1111 1111 - maximum positive value

    System.out.println((short) 0x3FFF);
    // 0011 1111 1111 1111 - minimum negative value

    System.out.println((short) 0xF);
    // 0000 0000 0000 1111 - positive 15

    System.out.println((short) 0x3FF1);

    // 0011 1111 1111 0001 - negative 15

    System.out.println(convert14bit((short) 0x3FFF)); // returns -1

    System.out.println(convert14bit((short) 0x3FF1)); // returns -15

}

public static final short convert14bit(short value)
{
    if ((value & 0x2000) > 0)
    {
        // negative number

        return (short) (value | 0xE000);
    }
    else
    {
        return value;
    }
}

}
