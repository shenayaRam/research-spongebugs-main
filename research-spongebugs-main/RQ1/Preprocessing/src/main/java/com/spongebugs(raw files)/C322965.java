package com.sorald;
public class C322965{
private int registrySize;

public void registerStudent() {
    if (registrySize >= 100)
    {   
        System.out.println("The maximum number of students allowed on this course is 100.");
    }
    else 
    {
        registrySize = registrySize + 1;
        System.out.println("You have been registered on the course.");
    }
}

}
