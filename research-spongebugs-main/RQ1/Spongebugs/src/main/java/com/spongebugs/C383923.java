package com.sorald;
public class C383923{
public String changeXY(String str) {
      int len = str.length();
      StringBuilder changedStr = new StringBuilder("");
      for(int i=0; i<len; i++){
          if(str.charAt(i) == 'x'){
              changedStr.append("y");
          }else{
              changedStr.append(str.charAt(i));
          }
      }

      if (len == 0)
        return str;

      return changedStr.toString();

}

}
