package com.sorald;
public class C349353{
String sql = "SELECT key, (col7 + col8 + col9)/3 FROM my_table" +
             " WHERE  on_off <> 'OFF' AND gauge_name=?" +
             " AND first_rec_time>=? AND last_rec_time<=?";

}
