package com.sorald;
public class C292171{
public boolean setISBN(int newISBN){       
       if((newISBN>=10000) &&(newISBN<=20000)){
           return true;
       }else{
           return false;
       }
}

}
