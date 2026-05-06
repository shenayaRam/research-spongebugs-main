package com.sorald;
public class C307014{
public String toHtml(String strPlain){
    if(strPlain==null || strPlain.trim().length()==0) return "";

    String res = strPlain.replaceAll("\\n","<BR/>");
    res = "<html>"+res+"</html>";
    return res;
}

}
