package com.sorald;
public class Interaction {
    game g = new game();

    public void walk(){
        System.out.println(g.getTime() - 1);
    }    
    public class game{
        int time;
        public int getTime() {
            return time;
        }
        public void setTime(int time) {
            this.time = time;
        }
    }
}

