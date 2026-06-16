package com.sorald;
public class C359200{
private String convertDate(String dataPar) {
    if(dataPar.length() > 0){
       return dataPar.replaceAll("-","");
    }
    return "NOVAL";
}

}
