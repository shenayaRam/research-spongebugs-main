package com.sorald;
public class C55861{
public boolean what (int num) // number to be tested is passed
{ 
boolean ans = true;   // default value
        for (int x = 2; (x*x <= num) && ans; x=x+1) //looping till num is found divisibl 
        {
            if ((num % x) == 0) 
            ans = false;   // ans is false in case num is not prime
        } 
        return ans; // num is prime
}

}
