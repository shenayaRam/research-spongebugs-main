package com.sorald;
public class C304283{
public final char MIN_DIGIT = '0';
public final char MAX_DIGIT = '9';

public String incrementedCode(String original) {
    if(original != null && !"".equals(original.trim())){
        StringBuilder buf = new StringBuilder(original);
        int i = buf.length() -1;
        while(i >= 0) {
           char c = buf.charAt(i);
           if(c >= MIN_DIGIT && c<= MAX_DIGIT){
               c++;
               if(c > MAX_DIGIT) { // overflow, carry one
                  if(buf.charAt(i - 1) > MAX_DIGIT){
                      buf.setCharAt(i, MIN_DIGIT);
                      buf.insert(i, "0");
                      return buf.toString();
                  }
                  buf.setCharAt(i, MIN_DIGIT);
                  i--;
                  continue;
               }
               buf.setCharAt(i, c);
               return buf.toString();
           }
           i--;
        }
        // overflow at the first "digit", need to add one more digit
        buf.insert(0, MIN_DIGIT);
        return buf.toString();
    }else{
        return "";
    }
}

}
