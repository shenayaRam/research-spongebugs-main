package com.sorald;
public class C329404{
public int sum(int in)
{
   if(in == 0) return 0;
   return in + sum(in - 1);
}

}
