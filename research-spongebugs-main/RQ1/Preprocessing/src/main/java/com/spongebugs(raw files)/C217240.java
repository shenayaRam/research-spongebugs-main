package com.sorald;
public class C217240{
public enum Layout {
    CHARGE("Charge", false, false),

    FESS("Fess", true, true),

    PALE("Pale", true, true),

    QUARTERLY("Quarterly", true, false),

    PARTY_PER_PALE("Party per pale", true, false),

    BORDURE("Bordure", true, false),

    PARTY_PER_BEND_SINISTER("Party per bend sinister", true, false),

    SCARPE("Scarpe", true, false),

    THREE("Three", false, false),

    COUNTERCHARGED("Countercharged", false, false);

    public final String name;
    public final boolean hasSecondary;
    public final boolean chargeInSecondary;

    private Layout(String name, boolean hasSecondary, boolean chargeInSecondary) {
        this.name = name;
        this.hasSecondary = hasSecondary;
        this.chargeInSecondary = chargeInSecondary;
    }
}

}
