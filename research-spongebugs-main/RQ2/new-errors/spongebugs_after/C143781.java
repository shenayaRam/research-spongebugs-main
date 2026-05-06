package com.sorald;
public class C143781{
public int compare(String o1, String o2) {
    if (o1.equals(o2)) return 0;
    if ("XX".equals(o1)) return -1;
    return ("XX".equals(o2)) ? 1 : o1.compareTo(o2);
}

}
