package com.sorald;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.NavigableMap;
import java.util.TreeMap;


public class KeyRange {

  static SimpleDateFormat df = new SimpleDateFormat("yy-MM-dd HH:mm:ss");

  public static void main(String[] args) throws Exception {

    Date[] dates = new Date[]{df.parse("2014-01-23 10:30:30"),
      df.parse("14-01-23 10:33:30"), df.parse("14-01-23 10:36:30"),
      df.parse("14-01-23 10:39:30"), df.parse("14-01-23 10:42:30")};
/**
 * use a treeMap, because it has sorted keys and it can be queried with from -> to values
 */
    TreeMap<Date, Object> data = new TreeMap<>();
    for(Date d : dates){
      data.put(d, null);
    }
    /**
     * use the subMap function to "query" the map by a range of sorted keys...this would be your query time span
     */
    NavigableMap<Date, Object> queryResult = data.subMap(df.parse("14-01-23 10:33:30"), true,  df.parse("14-01-23 10:39:30"), false);
    System.out.println(queryResult);
  }
}

