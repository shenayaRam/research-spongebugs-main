package com.sorald;
public class C287514{
public enum Result {
    SUCCESS("Success"),
    INVALID_UPLOAD_KEY("Invalid Upload Key"),
    UPLOAD_KEY_NOT_FOUND("Upload Key not found");

    private final String message;

    private Result(String message) {
        this.message = message;
    }

    @Override public String toString() {
        return message;
    }
}

}
