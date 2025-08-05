public class Parrot extends Bird{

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
    void makeNoise() {
        System.out.println(getName()+" is making noise");
    }

    @Override
    void jump() {
        System.out.println(getName()+"can not jump but fly");
    }

    @Override
    void fly() {
        System.out.println(getName()+" can fly");
    }
}
