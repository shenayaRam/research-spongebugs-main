package com.sorald;
public class C35294{
 String input = "Unfortunately, this removed all other 'dots' as well. My paragraph includes dates like Jan.13, 2014 , words like U.S and numbers like 2.2. How can I remove only the full stops?\n"+"Somthing is there.\n"+"Hello someone . What is this something ? ";

 String REGEX = "(\\.(?=[\\s\\n\\r]|$))";

 String x=input.replaceAll(REGEX, " ");

}
