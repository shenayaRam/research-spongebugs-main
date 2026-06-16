package com.sorald;
public class C10283{
    private Exception created;

    public C10283() {
        if (created == null) {
            throw new Exception();
        }
        // <code>
        created = new Exception();
        // </code>
    }

    public void setCreated(Exception newCreated) {
        this.created = newCreated;
        // <end issue>

    }

    public Exception getCreated() {
        return created;
    }
}