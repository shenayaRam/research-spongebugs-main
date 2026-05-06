package com.sorald;
public class C392155{
public static void main(String[] args) {
    // TODO Auto-generated method stub
    String input = "melanie rugullies eching trÃ¤gt dirndl darÃ¼ber das volksfestmadl stadt freising dÃ¼rfen begeistern fÃ¼r tanzsport ";
    //does not work
    input = input.replaceAll("( dÃ¼rfen )", " ");
    input = input.replaceAll("(\\sdÃ¼rfen\\s)", " ");
    input = input.replace(" dÃ¼rfen ", " ");

    //works ...
    //input = input.replaceAll("(\\sdarÃ¼ber\\s)", " ");
    //input = input.replaceAll("(\\smÃ¶chte\\s)", " ");
    //input = input.replace(" dÃ¼rfen", " "); //works but is not desired ...
    System.out.println(input);

}

}
