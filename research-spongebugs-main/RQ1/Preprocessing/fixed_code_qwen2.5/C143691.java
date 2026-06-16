package com.sorald;

public class C143691 {
    private static String getvalue(String content, String tagname)
    {
        // <ns:Name>XYZ</ns:Name> 
        int tagOpenIndex = content.indexOf(tagname + ">"); //returns the start index of the opening tag or -1 if it was not found
        int tagCloseIndex   = content.indexOf("</", tagOpenIndex); //returns the start index of the closing tag or -1 if it was not found
        String res = null;
        // How to find the total length of <Starttag> so that I can subtract it with the index of Endtag to get the value?
        if(tagOpenIndex != -1 && tagCloseIndex != -1 && content.indexOf(":" + tagname, tagCloseIndex) != -1){ // Firstly, you should be sure the opening and closing tags were both found in the String
            // The length of the opening tag = the length of the tag itself + 1 (the closing delimiter ">")
            int lenOpenTag = tagname.length() + 1;
            // the start index of the value enclosed in the tags is the start index of the opening tag + the length of the opening tag 
            int valueStartIndex = tagOpenIndex + lenOpenTag; 
            // you simply get the substring between the valueStartIndex and the start index of the closing tag
            res = content.substring(valueStartIndex, tagCloseIndex);
        }
        return res;
    }

}