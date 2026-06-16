package com.sorald;
public class C334277{
public boolean equals(Object object) {
    return this == object || (object != null && eq(this, object));
};

private static boolean eq(Object x, Object y) {
    return x.getClass() == y.getClass()
        && x.hashCode() == y.hashCode(); // safe because we have perfect hashing
}

}
