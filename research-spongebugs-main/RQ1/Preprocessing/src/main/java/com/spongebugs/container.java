package com.sorald;
import java.util.ArrayList;
import java.util.List;

public class container {
private static List<String> data = new ArrayList<String>();
//              for java 1.5-1.6 point type here ^^^^^^^ 
//              for java 1.7+ you can use new ArrayList<>();
public static List<String> getData() { return data;}
public static void setData(String a) { data.add(a);}
}

