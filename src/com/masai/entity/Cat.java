package com.masai.entity;

public class Cat extends Animal {


    public Cat(String name){
        super(name);
    }

    public void jump(){
        System.out.println(getName()+ " is jumping..!");
    }

    public void makeNoise(){
        System.out.println(getName()+" says Meow Meow!!!!");
    }

    public void eat(){
        System.out.println(getName()+" is eating!!!!!");
    }

    @Override
    void roam() {
        System.out.println(getName()+" fly.....");
    }

}
