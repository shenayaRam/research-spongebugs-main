package com.sorald;
public class C68938{
public void get(Object s)
{
    Class<?> buffer = s.getClass();

    while (buffer != null)
    {
        System.out.println(buffer);
        buffer = buffer.getSuperclass();

    }
}

}
