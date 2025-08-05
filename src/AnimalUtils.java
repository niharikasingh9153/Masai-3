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
}
