package com.sorald;
public class C340541{
public static void main(String[] args) {

    String parseMe = "/wps/wcm/connect/ae539d07-ce65-434e-9d9e-9e4ade8d4aa1/Extra+Talk+Time+Voucher_29_may.xls?MOD=AJPERES&CACHEID=ae539d07-ce65-434e-9d9e-9e4ade8d4aa1";
    String[] questionMarkTokens = parseMe.split("\\?");
    String beforeQuestionMark = questionMarkTokens[0];
    String[] slashTokens = beforeQuestionMark.split("/");
    String afterLastSlashBeforeQuestionMark = slashTokens[slashTokens.length - 1];
    System.out.println(afterLastSlashBeforeQuestionMark);
}

}
