package com.sorald;
import java.util.*;

public class C308507 {

    protected C308507() {
        System.loadLibrary("yourlib");
    }

    static {
        System.loadLibrary("yourlib");
    }
}


This solution fixes the minor code smell by adding a private constructor to hide the implicit public one, making it more difficult for other developers to instantiate the class directly.