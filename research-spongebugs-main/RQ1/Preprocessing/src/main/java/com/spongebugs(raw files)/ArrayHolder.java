package com.sorald;
public class ArrayHolder
{
    private String[] nameBag;

    public ArrayHolder(String[] nameBag)
    {
        this.setNameBag(nameBag); 
    }

    public String[] getNameBag()
    {
        return this.nameBag;
    }

    public void setNameBag(String[] nameBag)
    {
        this.nameBag = nameBag;
    }
    //by the way, if these functions break your limitations,
    //then it works even if nameBag is just a simple public variable
}

