package com.sorald;
public class C35670 {

    /**
     * Constructs a new instance of C35670 with name and gender.
     *
     * @param name The name of the participant.
     * @param isMale Whether the participant is male or female.
     */
    public C35670(String name, boolean isMale) {
        this.name = name;
        this.isMale = isMale;
    }

    /**
     * Returns a sentence describing the participant based on their gender and name.
     *
     * @return A string indicating whether the participant is male or female and their name.
     */
    public String createSentence(String name, boolean isMale) {
        return String.format("I met %s, %s was OK.", name, (isMale ? "he" : "she") );
    }
}