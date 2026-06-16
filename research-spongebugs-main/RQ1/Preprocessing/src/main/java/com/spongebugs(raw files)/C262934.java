package com.sorald;
public class C262934{
String trimFirstWord(String s) {
    return s.contains(" ") ? s.substring(s.indexOf(' ')).trim() : "";
}

}
