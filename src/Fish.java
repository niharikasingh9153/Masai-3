public class Fish extends Animal{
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
    void makeNoise() {
        System.out.println(getName()+" makes sound of shhhh shhh trrrr trrr.....");
    }

    @Override
    void jump() {
        System.out.println(getName()+" can not jump ");
    }
}
