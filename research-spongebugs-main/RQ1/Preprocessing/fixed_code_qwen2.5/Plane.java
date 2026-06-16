package com.sorald;

public class Plane {

   private int id; // Remove unused "id" private field. (CODE_SMELL, major)

   public void save() { 
      // persist the state of this
      // INSERT INTO PLANE(id) VALUES(?)
   }
}