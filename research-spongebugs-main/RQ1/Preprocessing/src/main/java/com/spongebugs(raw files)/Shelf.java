package com.sorald;
public class Shelf
{
    public int a;  

    public Shelf (int x)
    {
        this.a= x;
    }

    @Override
    public boolean equals(Object object)
    {
        boolean isEqual= false;

        if (object != null && object instanceof Shelf)
        {
            isEqual = (this.a == ((Shelf) object).a);
        }

        return isEqual;
    }
}

