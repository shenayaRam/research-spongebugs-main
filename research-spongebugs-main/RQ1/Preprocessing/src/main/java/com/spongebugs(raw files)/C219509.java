package com.sorald;
   import  java.util.regex.Matcher;
   import  java.util.regex.Pattern;    

class UserData  {

   private static final String REGEX = "clid=([0-9]+) +" +
      "cid=([0-9]+) +" +
      "client_database_id=([0-9]+) +" +
      "client_nickname=(\\w+) +" +
      "client_type=([0-9]+)";
   private static final Matcher mtchrRawDataGroups = Pattern.compile(REGEX).matcher("");

   private final String clid;
   private final String cid;
   private final int clientDbId;
   private final int clientType;  //Guessing this should be an enum
   private final String nickname;

   public UserData(String raw_data)  {
      mtchrRawDataGroups.reset(raw_data);
      if(!mtchrRawDataGroups.matches())  {
         throw  new IllegalArgumentException("raw_data=\"" + raw_data + "\"");
      }

      //All the parse-ints should be try-catched:
      clid = mtchrRawDataGroups.group(1);
      cid = mtchrRawDataGroups.group(2);
      clientDbId = Integer.parseInt(mtchrRawDataGroups.group(3));
      nickname = mtchrRawDataGroups.group(4);
      clientType = Integer.parseInt(mtchrRawDataGroups.group(5));
   }
   public String getClid()  {
      return  clid;
   }
   public String getCid()  {
      return  cid;
   }
   public int getClientDatabaseId()  {
      return  clientDbId;
   }
   public int getClientType()  {
      return  clientType;
   }
   public String getNickname()  {
      return  nickname;
   }
}

