package com.sorald;
public class C371179{
public static String addZeichenkette(String out, int i) {
    return i > 0 ? addZeichenkette(out + "bla", --i ) : out;
}    

}
