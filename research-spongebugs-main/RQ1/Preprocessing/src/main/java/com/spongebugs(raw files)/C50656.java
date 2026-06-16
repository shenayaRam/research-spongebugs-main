package com.sorald;
public class C50656{
String Column = "Product_One_60";
String[] parts = Column.split("_"); 

String Product = parts[0] + " " + parts[1]; // "Product One"
String Content = parts[2];                  // "60"

}
