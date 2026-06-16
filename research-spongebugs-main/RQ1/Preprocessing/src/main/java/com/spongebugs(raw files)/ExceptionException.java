package com.sorald;
public class ExceptionException
{

   public static void main( String[] args )
           throws Exception
   {
      Exception saved = null;
      try {
         throw new Exception( "A" );
      } catch( Exception ex ) {
         saved = ex;
      } finally {
         try {
            throw new Exception( "B" );
         } catch( Exception ex ) {
            if( saved != null )
               ex.addSuppressed( saved );
         }
      }
   }
}

