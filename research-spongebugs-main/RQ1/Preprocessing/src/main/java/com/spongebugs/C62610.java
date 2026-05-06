package com.sorald;
public class C62610{
public enum swap{
    a('b'),
    b('a'),
    t('r'),     
    r('t'),
    z('z');

    private swap(char c){
        this.value=c;
    }
    public final char value;
}

}
