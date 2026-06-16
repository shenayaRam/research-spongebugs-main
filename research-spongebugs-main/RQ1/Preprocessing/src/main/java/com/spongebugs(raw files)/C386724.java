package com.sorald;
public class C386724{
    String str = "offers/BESTOFFERS/FRTNE/FRPAR/2015-01-05?passengers=STANDARD:1&returnDate=2015-01-12&maxVia=0&withThac=false";

    String returnDate = str.split("&")[1].replaceAll
    ("returnDate=","").trim();

    String passengers= str.split("?")[1].split("&")[0].replaceAll
    ("passengers=","").trim();

}
