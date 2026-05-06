package com.sorald;
public class C120040{
public int getAceScore( int playerScoreWithoutAce ) {
    int aceScore = ( playerScoreWithoutAce + 11 <= 21 ) ? 11 : 1;
    return aceScore;
}

}
