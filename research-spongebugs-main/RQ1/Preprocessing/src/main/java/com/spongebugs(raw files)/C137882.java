package com.sorald;
class MyRecord{
    String order, name, group, number;
    //when calculate number, you need to convert number to number type such as long, double, etc
    public String getOrder() {
        return order;
    }
    public void setOrder(String order) {
        this.order = order;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getGroup() {
        return group;
    }
    public void setGroup(String group) {
        this.group = group;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return "order: " + order + "| name:" + name + "| number:" + number +"| group" + group;
    }

}

