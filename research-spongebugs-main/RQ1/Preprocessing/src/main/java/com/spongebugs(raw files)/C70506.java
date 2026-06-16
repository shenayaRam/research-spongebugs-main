package com.sorald;
public class C70506{
public static void main(String[] args) throws Exception {
    String files = "123456.XML";
    String pdfName = files.replaceAll("(?i)xml", "pdf");
    System.out.println(pdfName);
}

}
