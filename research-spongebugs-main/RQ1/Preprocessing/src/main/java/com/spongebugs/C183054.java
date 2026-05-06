package com.sorald;
public class C183054{
// I'm not sure about $FileName, that's probably meant to be a shell replace
// and here there is no shell.
ProcessBuilder pb = new ProcessBuilder("mv", 
    System.getenv("FileName"), "/bgw/feeds/ibs/incoming/");

}
