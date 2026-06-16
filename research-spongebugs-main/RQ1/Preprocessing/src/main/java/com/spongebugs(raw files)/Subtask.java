package com.sorald;


import java.util.Date;

public class Subtask implements Comparable<Subtask> {

    private String status;
    private Date resolutionDate;

    public Subtask(String status, Date resolutionDate) {
        super();
        this.status = status;
        this.resolutionDate = resolutionDate;
    }


    public String getStatus() {
        return status;
    }


    public Date getResolutionDate() {
        return resolutionDate;
    }

    @Override
    public int compareTo(Subtask o) {
        int compareToIgnoreCase = status.compareToIgnoreCase(o.getStatus());
        return compareToIgnoreCase==0?resolutionDate.compareTo(o.getResolutionDate()):compareToIgnoreCase;
    }

}

