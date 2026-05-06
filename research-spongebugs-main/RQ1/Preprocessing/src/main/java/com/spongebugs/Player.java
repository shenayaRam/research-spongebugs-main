package com.sorald;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * misc.Player
 * @author Michael
 * @link  http://stackoverflow.com/questions/21843505/calculating-max-field-goal-percentage-in-a-method-in-java-program
 * @since 2/17/14 10:07 PM
 */
public class Player {

    private final String firstName;
    private final String lastName;
    private final int numAttempts;
    private final int numMakes;

    public static void main(String[] args) {
        List<Player> team = new ArrayList<Player>() {{
            add(new Player("Larry", "Bird", 40, 80));
            add(new Player("Robert", "Parish", 4, 10));
            add(new Player("Dennis", "Johnson", 35, 50));
        }};
        System.out.println("before sort: " + team);
        Collections.sort(team, new Comparator<Player>() {
            @Override
            public int compare(Player that, Player other) {
                if (that.getFieldGoalPercentage() < other.getFieldGoalPercentage()) {
                    return -1;
                } else if (that.getFieldGoalPercentage() > other.getFieldGoalPercentage()) {
                    return +1;
                } else {
                    return 0;
                }
            }
        });
        System.out.println("after  sort: " + team);
    }

    public Player(String firstName, String lastName, int numMakes, int numAttempts) {
        this.firstName = (isBlank(firstName) ? "" : firstName);
        this.lastName = (isBlank(lastName) ? "" : lastName);
        this.numAttempts = (numAttempts < 0 ? 0 : numAttempts);
        this.numMakes = (numMakes < 0 ? 0 : numMakes);
        if (this.numMakes > this.numAttempts) {
            throw new IllegalArgumentException(String.format("number of makes %d cannot exceed number of attempts %d", numMakes, numAttempts));
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getNumAttempts() {
        return numAttempts;
    }

    public int getNumMakes() {
        return numMakes;
    }

    public double getFieldGoalPercentage() {
        double fieldGoalPercentage = 0.0;
        if (this.numAttempts > 0) {
            fieldGoalPercentage = ((double) numMakes)/numAttempts;
        }
        return fieldGoalPercentage;
    }

    public static boolean isBlank(String s) {
        return ((s == null) || (s.trim().length() == 0));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Player player = (Player) o;

        return firstName.equals(player.firstName) && lastName.equals(player.lastName);

    }

    @Override
    public int hashCode() {
        int result = firstName.hashCode();
        result = 31 * result + lastName.hashCode();
        return result;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("misc.Player{");
        sb.append("firstName='").append(firstName).append('\'');
        sb.append(", lastName='").append(lastName).append('\'');
        sb.append(", numAttempts=").append(numAttempts);
        sb.append(", numMakes=").append(numMakes);
        sb.append(", percentage=").append(getFieldGoalPercentage());
        sb.append('}');
        return sb.toString();
    }
}

