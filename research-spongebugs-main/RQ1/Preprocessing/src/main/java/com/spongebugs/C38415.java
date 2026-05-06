package com.sorald;
public class C38415{
/**
 * @param args
 */
public static void main(String[] args) {

    Update();
}
private static boolean IsTrue()
{
    return false;
}


public static void Update()
{
    if (IsTrue())
        DoSomething();
}
public static void DoSomething()
{
   System.out.println("In DoSomething");
}

}
