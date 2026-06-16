package com.sorald;
public class C120641{
public static String getTheUrlOfHref(String href){
    String url = href.replaceAll("^.*?href=\"([^\"]*)\".*", "$1");
    return url;
}

}
