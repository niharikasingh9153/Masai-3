package com.masai.stream;

public class Employee {
    private String name;
    private String role;
    private int salary;

    public Employee(String name, String role, int salary){
        this.name=name;
        this.role=role;
        this.salary=salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }


    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", role='" + role + '\'' +
                ", salary=" + salary +
                '}';
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
//    public void empMethod(){
//        List<String> eNames = Arrays.asList("Nihhu","Nisha","Niha","Udhav");
//        eNames.stream()
//                .filter()
//    }

    public void countWords(){

    }
}
