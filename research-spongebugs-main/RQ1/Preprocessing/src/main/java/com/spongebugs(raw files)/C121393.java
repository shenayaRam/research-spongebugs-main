package com.sorald;
public class C121393{
public long test(){
    long result = 0;
    for(int i=0;i<30_000;++i){
        for(int j=0;j<30_000;++j){
            Object obj1 = new Object();
            result = result ^ System.identityHashCode(obj1);
        }
    }
    return result;
}

}
