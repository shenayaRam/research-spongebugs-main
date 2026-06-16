package com.sorald;
public class C169520{
private String getUnicChars(String first, String second) {
            String result = "";
            for (int i = 0; i < first.length(); i++) {
                if (!second.contains(String.valueOf(first.charAt(i)))) {
                    result = result + first.charAt(i);
                }
            }

            return result;
        }


  public String yourMethod(String firstString, String secondString) {            
        return getUnicChars(firstString, secondString) + getUnicChars(secondString, firstString);
  }

}
