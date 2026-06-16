package com.sorald;
public class GameTest2{ // Class with switch-case (No ArrayList) ///
    private int STARREWARD; // the Star reward's variable ///
    private int levelNum; // The Level Num variable ///


    // Game Test 2 ///
    public GameTest2(){
        // This is used to make an object so we can test GameTest2's methods with our static main() method ///
    } // end gameTest2()


    // Get Current Level Num (Get's the current level the user is on) ///
    public int getCurrentLevelNum(){
        // Let's say the user chooses Level 1 ///
        return levelNum = 1;
        // This is only an example. This is the number representing the level the user chooses.
    } // end getCurrentLevelNum()


    // Set Star Reward Value (Checks level number and sets the STARREWARD variable accordingly, and then returns it) ///
    public int getStarRewardValue(){
        switch(getCurrentLevelNum()){
            case 0: STARREWARD = 1; break;
            case 1: STARREWARD = 3; break;
            case 2: STARREWARD = 2; break;
            // More switch-case statements ///
        }
        return STARREWARD; // return statement
    } // end setStarRewardValue()


    // Main ///
    public static void main(){
        GameTest2 g = new GameTest2();
        System.out.println("STARREWARD = " + g.getStarRewardValue());
    } // end main()
} // end class

