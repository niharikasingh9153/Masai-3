package com.masai.main;

import com.masai.entity.*;
import com.masai.enums.Day;
import com.masai.enums.OrderStatus;
import com.masai.enums.Status;
import com.masai.stream.Employee;
import com.masai.stream.StreamApi;
import com.masai.utils.AnimalUtils;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
//        Animal a = new Animal("Cat");
//        a.setName("Hercules");
//        a.getName();
//        a.display();
//
//        Animal b = new Animal("German Shephard");

//        Cat cat = new Cat("Billa");
//        cat.jump();

//        Animal an = new Cat("Billlllllliiiiiï");
////        an.jump() throws error
//        an.makeNoise();
//
////        Cat cc = new Animal("Harsh");  not allowed,
//        Cat c = (Cat)an; // we are forcing the system to refer to Cat
//
////        now it will run
//        c.jump();

//        Animal a = new Bat("Chamgaadar");


//        Bat b = new Bat("bat");
//        AnimalUtils au = new AnimalUtils();
//        au.addAnimal(d);
//        System.out.println();
//        au.addAnimal(c);
//        System.out.println();
//        au.addAnimal(b);
//        Animal a = new Bat("Chamgaadar");
//        au.addAnimal(a);
//        System.out.println();
//        a.sleep();
        AnimalUtils util = new AnimalUtils();
        Dog d = new Dog("Kutta");
        Cat c = new Cat("billi");
        Fish f = new Fish("fish");
        Ostrich o = new Ostrich("ostrich");
        util.addAnimal(new Parrot("Tota"));
        util.addNums(2, 3, 4, 5, 6);

        o.eat();

        f.jump();

        util.addAnimal(c);

        util.addAnimal(d);
        util.addAnimal(f);
        util.addmorenum(args);

//        OrderStatus os = new OrderStatus();

        Day today = Day.MONDAY;

        switch (today) {
            case MONDAY -> System.out.println("Start of the week");
            case FRIDAY -> System.out.println("End of the Week");
            default -> System.out.println("Enjoy normal day!!!!");
        }

        OrderStatus os = OrderStatus.DELIVERED;

//        switch (os){
//            case DELIVERED -> System.out.println("Delivered the order");
//            case PENDING -> System.out.println("Order is pending");
//            case PROCESSING -> System.out.println("Order is Processing");
//            case SHIFT -> System.out.println("Order is shifting");
//            default -> System.out.println("Choose correct!!!");
//        }

        Scanner sc = new Scanner(System.in);
        Order o1 = new Order(1, os);
        o1.printStatus();

//        Role role = Role.GUEST;
//
//        switch (role){
//            case ADMIN -> System.out.println("Admin Maharaj!!!!");
//            case USER -> System.out.println("User maharaj!!!!!!!");
//            case GUEST -> System.out.println("Welcoming the guest!!!!!");
//        }

        Status s = Status.SUCCESS;
        System.out.println("Status : " + s);
        System.out.println("Code : " + s.getCode());

//        Flyable ff = (S)-> System.out.println("can fly");

        StreamApi sa = new StreamApi();
        sa.evenNumbers();

//        List<Employee> employee = new ArrayList<>();
//        Employee e1 = new Employee("Niharika","Developer");
//        employee.add(e1);
//        Employee e2 = new Employee("Udhav","Software Developer");
//        employee.add(e2);

        List<Employee> employees = Arrays.asList(
                new Employee("Niha", "Developer",100000),
                new Employee("Uddu", "Sde",900000000),
                new Employee("Skku", "HR",24536),
                new Employee("Sim", "SDE",24536)


        );

        List<String> developers = employees.stream()
                .filter(n -> n.getRole().equalsIgnoreCase("sde"))
                .map(Employee::getName)
                .map(String::toUpperCase)
                .collect(Collectors.toUnmodifiableList());

        System.out.println(developers);

        List<Employee> sortedEmployee = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(Collectors.toList());

        System.out.println(sortedEmployee);

        //similar first letter

//        List<Employee> sortedBySalaryThenNameFirstLetter = employees.stream()
//                .sorted(Comparator.comparing(Employee::getSalary)
//                        .thenComparing(e -> e.getName().substring(0, 1)))
//                .collect(Collectors.toList());
//
//        System.out.println(sortedBySalaryThenNameFirstLetter);




    }
}