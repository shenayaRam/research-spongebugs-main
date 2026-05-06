package com.sorald;
public class C308520{
public void p(String f, String l) {
    boolean e=l==null||l.isEmpty();
    System.out.println(f==null||f.isEmpty()?e?"":l:e?f:f+", "+l);
}

}
