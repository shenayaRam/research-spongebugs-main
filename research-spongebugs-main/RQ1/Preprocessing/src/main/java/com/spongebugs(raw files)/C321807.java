package com.sorald;
public class C321807{
public static int numI(String test, char testChar)
{
    int num = 0;
    for (int i = 0; (i = test.indexOf(testChar, i) + 1) != 0; num++);
    return num;
}

}
