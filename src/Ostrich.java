public class Ostrich extends Bird{
    public Ostrich(String name) {
        super(name);
    }

    @Override
    void fly() {
        System.out.println(getName()+" makes sound");
    }

    @Override
    void eat() {
        System.out.println(getName()+" is Eating");

    }

    @Override
    void roam() {
        System.out.println(getName()+ "is eating");
    }

    @Override
    void makeNoise() {
        System.out.println(getName()+" is making noise");

    }

    @Override
    void jump() {
        System.out.println(getName()+ " can not jump");
    }
}
