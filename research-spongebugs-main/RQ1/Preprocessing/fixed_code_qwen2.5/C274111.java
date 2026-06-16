package com.sorald;
import java.io.Serializable;

public class C274111 implements Serializable {
    private String serializedField; // gets serialized

    private transient String field; // doesn't get serialized
}