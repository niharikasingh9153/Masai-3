package com.masai.entity;

public class Bat extends Animal implements Flyable{


    public Bat(String name) {
        super(name);
//        this.display();

    }

    @Override
    void eat() {
        System.out.println(getName()+" is eating now....");
    }

    @Override
    void roam() {
        System.out.println(getName()+" is roaming now");
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+" is making noise of shhrr shrrr shrr.....!");
    }

    @Override
    void jump() {
        System.out.println(getName()+" can not jump but fly");
    }

    public void BatHarm(){
        System.out.println(getName()+" harms: Yes");
    }


    @Override
    public void flying(String a) {
        System.out.println("fly");
    }
}
