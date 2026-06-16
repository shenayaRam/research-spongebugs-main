package com.sorald;
import java.util.*;

public class C351793 {
    // Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
    private C351793() {}

    // Remove this unused "lock" private field. (CODE_SMELL, major)
    private static Object lock = new Object();
}