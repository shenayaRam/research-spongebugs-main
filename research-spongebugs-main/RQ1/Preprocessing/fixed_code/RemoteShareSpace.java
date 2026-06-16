package com.sorald;
import java.io.File;

public class RemoteShareSpace {
   public static void main(String[] args) {

  try{
     // Works either way...

     //File f = new File("\\\\myServer\\ShareDir1\\ShareDir2\\ShareDir3");
     File f = new File("//myServer/ShareDir1/ShareDir2/ShareDir3");

     long totalSpace  = f.getTotalSpace();
     long usableSpace = f.getUsableSpace(); // unallocated / free disk space in bytes.
     long freeSpace   = f.getFreeSpace();   // unallocated / free disk space in bytes.

     boolean pathExists = f.exists();

     // if path exists
     if(pathExists)
     {

         System.out.println(" === Partition Detail ===");
         System.out.println("Total Space: " + totalSpace);
         System.out.println("Total size : " + totalSpace + " bytes");
         System.out.println("Space free : " + freeSpace + " bytes");

         System.out.println(" === mega bytes ===");
         System.out.println("Total size : " + totalSpace /1024 /1024 + " mb");
         System.out.println("Space free : " + freeSpace /1024 /1024 + " mb");
     }
  }catch(Exception e){
     e.printStackTrace();
 }
}
<end issue>