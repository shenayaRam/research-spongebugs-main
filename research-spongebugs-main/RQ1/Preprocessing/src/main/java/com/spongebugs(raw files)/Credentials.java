package com.sorald;
public class Credentials {

    private final String name;
    private final String password;
    private final String studentNumber;

    public Credentials(String name, String password, String studentNumber) {
        super();
        this.name = name;
        this.password = password;
        this.studentNumber = studentNumber;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (getClass() != obj.getClass())
            return false;
        Credentials other = (Credentials) obj;
        if (!this.name.equals(other.name)) {
            return false;
        }
        if (!this.password.equals(other.password)) {
            return false;
        }
        if (!this.studentNumber.equals(other.studentNumber)) {
            return false;
        }
        return true;
    }

}

