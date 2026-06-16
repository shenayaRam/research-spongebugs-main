package com.sorald;
public class C320221 {
    String s1 = "abc";

    // An object with value "abc" is created; s1 is a reference variable pointing to the newly created object

    String s2 = s1;

    String s3 = new String("abc");


    // A NEW object is created irrespective of the value. Thumb rule is whenever there is a new operator an "Object" will be created. Reference variable S3 is made to point the newly created object
}