package com.example.kr1;

public class Person {
    private String name;
    private int id;
    private Boolean isAdult;


    public Person() {}
    public Person(String name, int id, boolean isAdult) {
        this.name = name;
        this.id = id;
        this.isAdult = isAdult;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Boolean getIsAdult() { return isAdult; }


}