package com.sorald;
public class C51370{
public enum EmailSendingOption {

    SAMPLEMAIL("1"), BULKUSERS("2"), ALLUSERS("3");

    private int emailSendingOptionType;

    private EmailSendingOption(String optionType) {
        int value = Integer.parseInt(optionType.trim());
        emailSendingOptionType = value;
    }

    public int getEmailSendingOption() {
        return emailSendingOptionType;
    }

}

}
