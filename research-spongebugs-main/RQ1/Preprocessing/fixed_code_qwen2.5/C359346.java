package com.sorald;

// Add a private constructor to hide the implicit public one. (CODE_SMELL, major)
public class C359346 {

    public static boolean isHorizontalSolved(char[][] spelplan) {
        for (int y = 0; y < spelplan.length; ++y) {
            // FÃ¶r varje rad kolla om varje kolumn Ã¤r fylld
            boolean solved = true;
            char first = spelplan[0][y];
            for (int x = 0; x < spelplan[y].length; ++x) {
               if (spelplan[x][y] == ' ') || first != spelplan[x][y]) {
                  // Om en kolumn inte Ã¤r fylld sÃ¥ Ã¤r raden inte klar
                  // Om en kolumn i raden Ã¤r fylld med olika tecken sÃ¥ Ã¤r den inte klar
                  solved = false;
               }
            }

            if (solved == true) {
               return true;
            }
        }
        return false;
    }
}