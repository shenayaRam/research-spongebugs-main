package com.sorald;
public class C111449{
public interface Syncable<T extends Syncable<T>> {
    public void sync(T other);
}

}
