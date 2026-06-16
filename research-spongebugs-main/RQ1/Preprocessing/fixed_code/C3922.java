package com.sorald;

import java.util.Objects;

public class C3922 {
    // Remove the unused "id" private field. (CODE_SMELL, major)
    private Long id;

    public C3922(Long id) {
        if (Objects.isNull(id)) {
            throw new IllegalArgumentException("Id cannot be null");
        }
        this.id = id;
    }

    public void setId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Id cannot be null");
        }
        this.id = id;
    }

    // Other methods and constructors can remain unchanged.
}