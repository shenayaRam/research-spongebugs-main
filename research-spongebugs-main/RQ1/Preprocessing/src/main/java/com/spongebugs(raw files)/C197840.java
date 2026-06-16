package com.sorald;
public class C197840{
   public Double getNumber( String str ) {
    str = str.replace("'", "").replace(",","").replace(" ","").trim();

    try {
        Double num = Double.parseDouble(str);
        return num;
    } catch( NumberFormatException nfe ) {
        nfe.printStackTrace();
        return 0.0;
    }
}

}
