package com.sorald;

public class C358014 {
private static boolean isCodeSpecial(String code) {
    switch (code.toUpperCase()) { // Convert code to upper case so that you don't have to do case sensitive search
        case "AA": // A special case for AA, AB, etc.
        case "AB": // Another special case
        case "SS": // Another special case
        case "DD": // Another special case
        case "YY": // Another special case
        case "ZZ": // Another special case
        case "AX": // Special case for AX
            return true;
    }
    return false;
}