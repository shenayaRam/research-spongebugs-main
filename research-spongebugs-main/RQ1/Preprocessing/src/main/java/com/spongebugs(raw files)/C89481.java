package com.sorald;
public class C89481{
public static String removeHTMLTags(String original){
    return original.replaceAll("<[^>]+>", "");
}

}
