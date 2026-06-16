package com.sorald;
public class C299820{
public static String findTopToBottom(char[][] board, String word) {
    char[] letters = word.toCharArray();

    if (letters.length <= board.length) {
        int lettersIndex = 0;

        for (int r = 0; r < board.length; r++) {

            // scan horizontally
            for (int c = 0; c < board[r].length; c++) {
                if (board[r][c] == letters[0]) {
                    // found first letter now scan vertically
                    lettersIndex++;

                    // now go down
                    for (int r1 = r+1; r1 < board.length; r1++) {
                        if (c < board[r1].length && board[r1][c] == letters[lettersIndex]) {
                            lettersIndex++;

                            if (lettersIndex == letters.length) {
                                return "String " + word + " found in row=" + r + " col=" + c;
                            }
                        } else {
                            // no break it
                            lettersIndex = 0;
                            break;
                        }
                    }

                }// found first
            }
        }
    }

    return "String " + word + " not found";
}

}
