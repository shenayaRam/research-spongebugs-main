package com.sorald;
public class C81908{
public static void main(String[] args) throws Exception {
    String[] all = new String[15];
    String[] some = new String[] { "one", "two", "three" };
    String[] more = new String[] { "four", "five" };

    System.arraycopy(some, 0, all, 0, some.length);
    System.arraycopy(more, 0, all, some.length, more.length);

    for (String value : all) System.out.println(value);
}

}
