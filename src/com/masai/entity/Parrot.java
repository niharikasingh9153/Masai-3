package com.masai.entity;

public class Parrot extends Bird implements Flyable{

    public Parrot(String name) {
        super(name);
    }

    @Override
    void eat() {
        System.out.println(getName()+ "is eating");
    }

    @Override
    void roam() {
        System.out.println(getName()+" is roaming");
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+" is making noise");
    }

    @Override
    void jump() {
        System.out.println(getName()+"can not jump but fly");
    }


    @Override
    public void flying(String a) {
        System.out.println("Fly");
    }
}
