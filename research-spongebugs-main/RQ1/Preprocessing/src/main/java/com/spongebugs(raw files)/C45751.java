package com.sorald;
public class C45751{
public boolean postCodeInRange(String postCode, String zone) {
    return postCode.compareTo(zone.substring(0, 3)) >= 0 
        && postCode.compareTo(zone.substring(4)) <= 0;
}

}
