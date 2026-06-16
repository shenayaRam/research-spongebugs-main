package com.sorald;
public class C358014{
private static boolean isCodeSpecial(String code){
    switch(code.toUpperCase()){ //Convert code to upper case so that
        case "AA":              //you don't have to do case sensitive search
        case "AB":
        case "SS":
        case "DD":
        case "YY":
        case "ZZ":
        case "AX":
            return true;
    }
return false;
}

}
