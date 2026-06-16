package com.sorald;
public class C361406{
public long[] methodName(String[] args){
    final int N = args.length;    
    final long[] a = new long [N];
    for (int i = 0; i < N; ++i) 
        a[i] = Long.parseLong (args[i]);
    return a;
}

}
