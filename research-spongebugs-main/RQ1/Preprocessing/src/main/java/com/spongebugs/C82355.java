package com.sorald;
class Rule implements Comparable<Rule>{
    String firstPart;
    String secondPart;
    int priority;
    //constructor
    //getters and setters

    @Override
    public int compareTo(Rule other){
         return Integer.compare(this.priority, other.priority);
    }
}

