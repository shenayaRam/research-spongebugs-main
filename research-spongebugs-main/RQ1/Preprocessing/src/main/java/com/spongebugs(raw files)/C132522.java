package com.sorald;
class MyThing {
    private int groupId;
    public int getGroupId(){return groupId;}

    // new code to add...
    @Override
    public int hashCode() {
        return groupId;
    }
    @Override
    public boolean equals(Object o) {
        return (o instanceof MyThing
             && (groupId == ((MyThing)o).groupId));
    }
}

