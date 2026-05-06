package com.sorald;
public class MyContainer {

    private int teamID;
    private String foundationDate;
    private String foundator;
    private int disputePercentage;
    private int reputation;

    public MyContainer() {
        // Constructor code.
    }

    public int getTeamID() {
        return teamID;
    }

    public void setTeamID(int teamID) {
        this.teamID = teamID;
    }

    public String getFoundationDate() {
        return foundationDate;
    }

    public void setFoundationDate(String foundationDate) {
        this.foundationDate = foundationDate;
    }

    public String getFoundator() {
        return foundator;
    }

    public void setFoundator(String foundator) {
        this.foundator = foundator;
    }

    public int getDisputePercentage() {
        return disputePercentage;
    }

    public void setDisputePercentage(int disputePercentage) {
        this.disputePercentage = disputePercentage;
    }

    public int getReputation() {
        return reputation;
    }

    public void setReputation(int reputation) {
        this.reputation = reputation;
    }
}

