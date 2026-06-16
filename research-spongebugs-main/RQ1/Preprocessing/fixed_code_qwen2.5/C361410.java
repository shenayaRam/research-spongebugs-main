package com.sorald;
public class C361410{
static long[] getValues(String[] args){
    long []a = new long [args.length];
    for (int i = 0; i < args.length; ++i) 
        a[i] = Long.parseLong (args[i]);
    return a;
}

void main(String[] args){
// Remove this unused "values" local variable. (CODE_SMELL, minor)
long[] values = getValues(args); 
do some code magic with those values
}