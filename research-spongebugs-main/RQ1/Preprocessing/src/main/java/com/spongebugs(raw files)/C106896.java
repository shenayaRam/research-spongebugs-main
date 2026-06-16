package com.sorald;
public class C106896{
public String createUsername(final String partialUsername, final int index) {
    if( index < 10 ) {
        return partialUsername + "00" + index;
    }
    if( index < 100) {
        return partialUsername + "0" + index;
    }
    return partialUsername + index;
}

}
