package com.sorald;
public class C310619{
public static void main (String[] args)
{
    Runtime run = Runtime.getRuntime();
    try {
        run.exec("cmd /c CustomURI:");
    } catch (Exception ex) {
        System.err.println(ex.toString());
    }
}

}
