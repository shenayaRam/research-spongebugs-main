package com.sorald;
class Gerbil {
    String lab_id;
    String name;
    boolean isBite;
    public int[] eat;

    public Gerbil(int x) {
        eat = new int[x];
    }

    public String getLab_id() {
        return lab_id;
    }

    public void setLab_id(String lab_id) {
        this.lab_id = lab_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isBite() {
        return isBite;
    }

    public void setBite(boolean isBite) {
        this.isBite = isBite;
    }

    public void setEat(int a, int b) {
        eat[a]=b;
    }

    public int getEat(int a){
        return eat[a];
    }
}

class Y {
     private static final int gerbil_no = 0;
     Gerbil[] gerbils = new Gerbil[gerbil_no];
    void foo() {
        // initializing the Food class into the Gerbil Class
        for (int x = 0; x < gerbils.length; x++) {
            gerbils[x] = new Gerbil(10  /* You had types here */);
            gerbils[x].setName("Hello");
        }
    }
    Boolean search (String str) {
        for (int i = 0, length = gerbils.length; i < length; i++)
            if (gerbils[i].name.compareTo(str) == 0)
                return true; 
        return false;
    }
}

