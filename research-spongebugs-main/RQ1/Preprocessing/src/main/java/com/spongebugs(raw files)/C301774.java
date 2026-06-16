package com.sorald;
public class C301774{
String input = "_HTML_1__BODY_1__FORM_1__INPUT_3_";

String output = input.replaceAll("_(\\d+)_", "[$1]").replaceAll("_", "/");
// output = /HTML[1]/BODY[1]/FORM[1]/INPUT[3]

}
