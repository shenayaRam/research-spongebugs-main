package com.sorald;
/**
   <P>{@code java EnumXmpl}</P>
 **/
public class EnumXmpl  {
   public static final void main(String[] igno_red)  {
      System.out.println("BOX: " + eShape.BOX.getSize());
      System.out.println("GRID: " + eShape.GRID.getSize());
      System.out.println("GAME: " + eShape.GAME.getSize());
   }
}

interface ShapeConstants  {
   int iBOX_PXLS = 5;
   int iGRID_BOXES = 30;
}
enum eShape implements ShapeConstants  {
   BOX(iBOX_PXLS),
   GRID(iGRID_BOXES),
   GAME(iBOX_PXLS * iGRID_BOXES);

   private final int iSz;

   eShape(int i_size)  {
      iSz = i_size;
   }
   public final int getSize()  {
      return  iSz;
   }
}

