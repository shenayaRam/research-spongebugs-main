package com.sorald;
public class C45750{
public boolean postCodeInRange(String postCode, String zone)
{
    String minCode = zone.substring(0, 3);
    String maxCode = zone.substring(4, 7);
    return minCode.compareTo(postCode) <= 0 && postCode.compareTo(maxCode) <= 0;
}

}
