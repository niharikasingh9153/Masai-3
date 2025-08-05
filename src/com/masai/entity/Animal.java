package com.masai.entity;

public abstract class Animal {
    private String name;

    public Animal(){};
    public Animal(String name) {
        this.name = name;
    }

    abstract void eat();
    abstract void roam();
    public abstract void makeNoise();
//
    abstract void jump();

    public void sleep(){
        System.out.println(name+" is sleeping");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void display() {
        this.eat();
        this.makeNoise();
        this.roam();
        this.sleep();
    }


}
