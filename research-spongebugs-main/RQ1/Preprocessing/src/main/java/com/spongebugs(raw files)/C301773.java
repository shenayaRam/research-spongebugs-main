package com.sorald;
public class C301773{
 public static void main(String []args){
    String inp = "_HTML_1__BODY_1__FORM_1__INPUT_3_";

    String out = "";
    int state = 0;
    for (int i=0; i<inp.length(); i++) {
        if (inp.charAt(i) == '_') {
            switch (state) {
                case 0:
                    out += "/";
                    break;
                case 1:
                    out += "[";
                    break;
                case 2:
                    out += "]";
                    break;
                default:
                    throw new RuntimeException();
            }
            // Next state
            state = (state + 1) % 3;
        } else {
            out += inp.charAt(i);
        }
    }

    System.out.println(out);
    // Returns "/HTML[1]/BODY[1]/FORM[1]/INPUT[3]"
 }

}
