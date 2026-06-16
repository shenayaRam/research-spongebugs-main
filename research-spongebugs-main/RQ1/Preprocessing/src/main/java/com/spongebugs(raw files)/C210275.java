package com.sorald;
public class C210275{
public <T> boolean isObjectT(Class<T> type, Object object){
    return object.getClass().isAssignableFrom(type);
}

}
