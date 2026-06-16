package com.sorald;
public class C235666{
public static void main(String[] arguments)
{
    String firstC[], secondC[];

    firstC = new String[] {"A","B","C"};
    secondC = new String[] {"x","y","z"};
    StringBuilder  builder = new StringBuilder();
    for (int i = 0; i < firstC.length; i++) {
        builder.append(firstC[i]);
        builder.append(secondC[i]);
    }
    System.out.println(builder.toString()); 
}

}
