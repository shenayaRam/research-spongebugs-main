package com.sorald;
class MyModelClass {

    private EqualsImpl<MyModelClass> equalsImpl;

    public MyModelClass(EqualsImpl<MyModelClass> equalsImpl) {
        super();
        this.equalsImpl = equalsImpl;
    }

    @Override
    public boolean equals(Object obj) {
        return equalsImpl.equals(this, obj);
    }

    @Override
    public int hashCode() {
        return equalsImpl.hashCode(this);
    }

}

interface EqualsImpl<C> {

    public boolean equals(C obj1, Object obj2);

    public int hashCode(C obj);

}

