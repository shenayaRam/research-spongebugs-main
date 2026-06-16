package com.sorald;
public class DummyBean {

    private Integer[] instant = new Integer[9];
    private Integer state;
    private String dummy;

    public DummyBean() {
    }

    public DummyBean(DummyBean another) {
        this.dummy = another.getDummy();
        setInstant(another.getInstant());
        this.state = another.getState();
    }

    Integer[] getInstant() {
        return instant;
    }

    final void setInstant(Integer[] arr) {
        for (int index = 0; index < 9; index++) {
            this.instant[index] = arr[index];
        }
    }

    Integer getState() {
        return state;
    }

    void setState(Integer state) {
        this.state = state;
    }

    String getDummy() {
        return dummy;
    }

    void setDummy(String dummy) {
        this.dummy = dummy;
    }
}

