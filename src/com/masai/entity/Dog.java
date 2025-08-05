package com.masai.entity;

public class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    public void makeNoise(){
        System.out.println(getName()+" bowww bowww !!!!!!!");
    }

    @Override
    void jump() {
        System.out.println(getName()+" can not jump");
    }

    public void roam(){
        System.out.println(getName()+" is roaming");
    }
    public void eat(){
        System.out.println(getName()+" is eating");
    }
    public void play(){
        System.out.println(getName()+" is playing");
    }
}
