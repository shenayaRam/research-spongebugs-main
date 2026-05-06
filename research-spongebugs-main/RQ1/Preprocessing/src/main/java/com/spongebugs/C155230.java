package com.sorald;
public class C155230{
private enum Direction{
    North(1,1),
    South(-1,-1),
    West(-1,0),
    East(1,0);

    public int position1, position2;

    Direction(int i, int j){
        position1=i;
        position2=j;
    }
}

}
