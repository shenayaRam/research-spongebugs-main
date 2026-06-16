package com.sorald;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Reference
{
  public static void main(String[] args)
  {
    List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
    System.out.println(list);

    // Just collect even numbers and start referring the new list as the original one.
    list = list.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
    System.out.println(list);
  }
}

