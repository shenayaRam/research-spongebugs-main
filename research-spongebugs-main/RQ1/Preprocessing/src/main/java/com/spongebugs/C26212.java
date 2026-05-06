package com.sorald;
public class C26212{
void smiley (int n, int sum) { 
 for (int i = 0; i < n * 100; ++i) { 
    for (int j = n; j > 0; j--) 
       sum++; 
    for (int k = 0; k < i; ++k) 
       sum++; 
    } 
} 

}
