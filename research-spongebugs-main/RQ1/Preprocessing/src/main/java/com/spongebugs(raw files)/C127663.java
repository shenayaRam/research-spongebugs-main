package com.sorald;
public class C127663{
public static String removeExtension(String file){
  return file.replaceFirst("[.][^.]+$", "");
}

}
