package com.sorald;
public class C197982{
final String query = "select sum(spend) from test where time = date_add('2008-12-31', 1) and product_name = 'test123'";
final String newQuery = query.replaceAll("date_add\\((.*),\\s*([0-9]+)\\)", "date_add($1, interval $2 day)");

}
