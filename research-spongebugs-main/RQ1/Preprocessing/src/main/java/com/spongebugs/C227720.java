package com.sorald;
public class C227720{
enum Day {
    Monday,
    Tuesday,
    Wednesday,
    Thursday,
    Friday,
    Saturday,
    Sunday;

    public static Day forName(String name) {
        for (Day value : values()) {
            if (value.name().equals(name)) {
                return value;
            }
        }
        return null;
    }
}

}
