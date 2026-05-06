package com.sorald;
public class C303399{
//Pass an array if integers as arguments
//Counts the number of distinct continuous "shapes"(blocks of non-zero integers).
public static int countShapes(int[][] image){
    //this boolean array keeps track of what pixels have been included in a shape
    boolean[][] pixelsInShape = new boolean[image.length][image[0].length];
    int shapeCount=0;
    for(int i = 0; i < image.length; i++){
        for(int j = 0; j < image[0].length; j++){
            if(image[i][j]!=0 && !pixelsInShape[i][j]){
                shapeCount++;
                findShape(image,pixelsInShape,i,j);
            }
        }
    }
    return shapeCount;
}

public static void findShape(int[][] image, boolean[][] pixelsInShape, int row, int col){
    //before being  included in a shape, a pixel must be withing the bounds of the image, not zero, and not already in a shape
    if(row >= 0 && row < image.length && col >= 0 && col < image[0].length && image[row][col]!=0 && !pixelsInShape[row][col]){
        //marks the pixel included in the inclusion array
        pixelsInShape[row][col]=true;
        //recursive calls to all neighboring pixels.
        findShape(image,pixelsInShape,row,col+1);
        findShape(image,pixelsInShape,row,col-1);
        findShape(image,pixelsInShape,row-1,col);
        findShape(image,pixelsInShape,row+1,col);
        findShape(image,pixelsInShape,row-1,col+1);
        findShape(image,pixelsInShape,row+1,col+1);
        findShape(image,pixelsInShape,row-1,col-1);
        findShape(image,pixelsInShape,row+1,col-1);
    }
}

}
