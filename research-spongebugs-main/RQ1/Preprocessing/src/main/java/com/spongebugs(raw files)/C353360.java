package com.sorald;
public class C353360{
public String getEmailParsing(String email){
    return email.replaceAll("[@.]+","_");
}

}
