package com.sorald;
public class Breakpoint
{
  public Breakpoint()
  {
    double start = 0;
    double end = 1;

    double n = 4;

    double difference = (end - start) / n;
    double value = start;

    while (value < end)
    {
      value += difference;
      System.out.println(value);
    }
  }

  public static void main(String[] args)
  {
    new Breakpoint();
  }
}

