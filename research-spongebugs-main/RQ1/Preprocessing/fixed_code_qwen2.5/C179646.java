package com.sorald;

private C179646() {
    // Initialize static fields here
}

public class C179646 {
    // <end issue>

    private static final String DATABASE_CREATE_USER = "create table UserInfo("
        + "_id VARCHAR(20)," + "userGOAL VARCHAR(20),"
        + "userName VARCHAR(20)," + "userEmail VARCHAR(20)," + "userDOB VARCHAR(20)," // <end issue>
        + "userHeight VARCHAR(10),"
        + "userWeight VARCHAR(10)," + "userGender VARCHAR(10)," + "userZIP VARCHAR(10) "+ ")";
}