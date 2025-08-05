package com.masai.utils;

import com.masai.entity.Animal;
import com.masai.entity.Bat;
import com.masai.entity.Cat;
import com.masai.entity.Dog;

public class AnimalUtils {
    public void addAnimal(Animal animal){
        System.out.println("animal Added! "+animal.getName());
        animal.makeNoise();

        if(animal instanceof Cat) {
            Cat cat = (Cat) animal;
            cat.jump();
        }else  if(animal instanceof Dog){
            Dog dog = (Dog) animal;
            dog.play();
        } else if(animal instanceof Bat){
            Bat bat = (Bat) animal;
            bat.BatHarm();
        }
    }

    public void addNums(int... a){
        int sum =0;
        for( int num: a){
            sum+=num;
        }
        System.out.println(sum);

    }

    public void addmorenum(String... s){
        int sum=0;
        for (String aa:s){
            sum+=Integer.parseInt(String.valueOf(aa));

        }
        System.out.println(sum);
    }
}
