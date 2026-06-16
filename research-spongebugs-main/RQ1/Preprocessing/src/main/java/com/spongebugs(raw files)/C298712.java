package com.sorald;
class Room {
    Room[] exit = new Room[4];

    public Room() {

    }

    public Room southExit(Room room) {
        exit[1] = room;
        return this;
    }

    public Room eastExit(Room room) {
        exit[2] = room;
        return this;
    }

    //...
}

