package com.sorald;
public class C114518{
public enum TaskStatus {
    None,
    TaskCreated, 
    TaskDeleted;

    @Override
    public String toString() {
        // Replace upper-case with a space in front, remove the first space.
        return super.toString()
            .replaceAll("\\p{U}", " $0")
            .replaceFirst("^ ", "");
    }
}

}
