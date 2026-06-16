package com.sorald;
public class C295738{
public interface JREntityListener<T> {
    public Class getTarget();
    public void postUpdate(T t) throws Exception;
    public void postCreate(T t) throws Exception;
    public void preMerge(T t) throws Exception;
    public void postMerge(T t) throws Exception;
    public void prePersist(T t) throws Exception;
    public void postPersist(T t) throws Exception;
}

}
