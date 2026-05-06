package com.sorald;
public class C143528{
public static void main(String... args) {
    Object o = new Object[]{"one", "two"};
    if (o != null && o.getClass().isArray()) {
        for (Object each : (Object[])o) {  // no compile error, of course
            System.out.println(each);
        }
    }
}

}
