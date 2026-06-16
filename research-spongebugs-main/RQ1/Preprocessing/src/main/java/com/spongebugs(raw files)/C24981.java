package com.sorald;
public class C24981{
public enum Type {
        MAIN(1, "desc1"),
        UK(2, "desc2"),
        SUB(4, "desc4");

        private int id;
        private String desc;

        Type(int id, String desc) {
            this.id = id;
            this.desc = desc;
        }
        public String getDescription() {
             return  desc;
        }

        public int getType() {
            //return id;
            return 1+2 + 3+ id;
        }
    }

}
