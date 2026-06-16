package com.sorald;

class DTO1 {

    // Remove this unused "attribute1" private field. (CODE_SMELL, major)
    private String attribute1;

    // Remove this unused "attribute2" private field. (CODE_SMELL, major)
    private String attribute2;

    // Remove this unused "attribute3" private field. (CODE_SMELL, major)
    private String attribute3;
}

class DTO2 extends DTO1 {

    // Remove this unused "attribute4" private field. (CODE_SMELL, major)
    private String attribute4;

    public String getAttribute4() {
        return attribute4;
    }

    public void setAttribute4(String attribute4) {
        this.attribute4 = attribute4;
    }
}