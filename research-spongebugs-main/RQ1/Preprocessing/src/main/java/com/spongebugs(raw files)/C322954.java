package com.sorald;
public class C322954{
public void registerStudent(int register) {
    if (register >= 100)
    {   
        System.out.println("The maximum number of students allowed on this course is 100.");
    }
    else 
    {
        register = register + 1;
        System.out.println("You have been registered on the course.");
    }
}

}
