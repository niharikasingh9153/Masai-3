package com.masai.entity;

public class Ostrich extends Bird {
    public Ostrich(String name) {
        super(name);
    }

//    @Override
//    void fly() {
//        System.out.println(getName()+" makes sound");
//    }

    @Override
    public void eat() {
        System.out.println(getName()+" is Eating");

    }

    @Override
    void roam() {
        System.out.println(getName()+ "is eating");
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+" is making noise");

    }

    @Override
    public void jump() {
        System.out.println(getName()+ " can not jump");
    }


    @Override
    public void flying(String a) {
        System.out.println("fly");
    }
}
