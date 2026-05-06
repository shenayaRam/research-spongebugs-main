package com.sorald;
public class C359204{
private String convertDate(String dataPar) {
    final String year = dataPar.substring(0, 4);
    final String month = dataPar.substring(5, 7);
    final String day = dataPar.substring(8, 10);

    return year + month + day;
}

}
