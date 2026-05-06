package com.sorald;
public class C130445{
  private String trimStringAfterOccurance(String link, String occuranceString) {

    Integer  occuranceIndex =  link.indexOf(occuranceString);

    String trimmedString = (String) link.subSequence(0, occuranceIndex + occuranceString.length() );    

    System.out.println(trimmedString);

    return trimmedString;
}

}
