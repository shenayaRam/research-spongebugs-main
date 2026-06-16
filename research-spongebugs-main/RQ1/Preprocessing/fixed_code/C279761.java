package com.sorald;
public class C279761 {
    String str = "10841-F-13930426-omme-salame--hamsare-geramiye-rasoule-khoda_split_005.png";
    String last = str.substring(str.lastIndexOf("_") + 1);
    String[] lastParts = last.split("\\.");
    int integetPart = Integer.valueOf(lastParts[0]);
}