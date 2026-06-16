package com.sorald;
public class C89480{
public static String removeHTMLTags(String original){
    return original.replaceAll("(?s)<.+?>", "");
}

}
