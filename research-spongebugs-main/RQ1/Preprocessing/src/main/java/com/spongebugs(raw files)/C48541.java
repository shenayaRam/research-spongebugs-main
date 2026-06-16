package com.sorald;
public class C48541{
public String tracePoint()
{
    String trace = "";
    Throwable t = new Throwable();
    StackTraceElement[] s = t.getStackTrace();
    for(int i=0; i<s.length; i++)
    {
        trace += s[i] + "\n";
    }
    return trace;
}

}
