package com.sorald;
public class C345639{
String sql = "Select *"
    + " From Account"
    + " inner join CustomerAccount"
    + " on accountid = id"
    + " where customerid = ?";

}
