package com.sorald;
public class C293493{
private static boolean checkInvalidCharacters (String identity) {
   return !identity.matches("[-\\w/.%:]+");
}

}
