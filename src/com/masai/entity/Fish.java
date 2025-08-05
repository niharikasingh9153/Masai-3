package com.masai.entity;

public class Fish extends Animal implements Swimmable{
    public Fish(String name){
        super(name);
    }
    @Override
    void eat() {
        System.out.println(getName()+" is eating daana.....");
    }

    @Override
    void roam() {
        System.out.println(getName()+" roams in water.....");
    }

    @Override
    public void makeNoise() {
        System.out.println(getName()+" makes sound of shhhh shhh trrrr trrr.....");
    }

    @Override
    public void jump() {
        System.out.println(getName()+" can not jump ");
    }



    @Override
    public void swim() {
        System.out.println(getName()+" can swim");
    }
}
