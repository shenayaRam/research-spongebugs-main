package com.sorald;


import java.util.ArrayList;
import java.util.List;

public class Counter {

    private List<CharacterCount>    characterCounts;

    public Counter() {
        this.characterCounts = new ArrayList<CharacterCount>();
    }

    public void countString(String s) {
        s = s.toLowerCase();
        for (int i = 0; i < s.length(); i++) {
            CharacterCount cc = new CharacterCount(s.charAt(i));
            addCharacterCount(cc);
        }
    }

    private void addCharacterCount(CharacterCount cc) {
        for (CharacterCount count : characterCounts) {
            if (count.getCharacter() == cc.getCharacter()) {
                count.setCount(count.getCount() + 1);
                return;
            }
        }
        cc.setCount(1);
        characterCounts.add(cc);
    }

    public String returnString() {
        StringBuilder builder = new StringBuilder();
        for (CharacterCount count : characterCounts) {
            builder.append(count.getCharacter());
            builder.append(count.getCount());
        }
        return builder.toString();
    }

    public static void main(String[] args) {
        String s = "For loop that counts how many characters " +
                "repeat in a string, then removes the repeated " +
                "characters";
        Counter counter = new Counter();
        counter.countString(s);
        System.out.println(s + " = " + counter.returnString());
    }

    public class CharacterCount {
        private char    character;
        private int     count;

        public CharacterCount(char character) {
            this.character = character;
        }

        public int getCount() {
            return count;
        }

        public void setCount(int count) {
            this.count = count;
        }

        public char getCharacter() {
            return character;
        }

    }
}

