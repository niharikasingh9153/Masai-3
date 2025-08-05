package com.masai.main;

import com.masai.entity.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class FunctionalInterfaceDemo{
    public static void main(String[] args) {
//        MathOperration op = new MathOperationAddition();
//        System.out.println("ADD : "+op.operation(3,6));

        MathOperration add = new MathOperration() {

            @Override
            public int operation(int a, int b) {
                return a + b;
            }
        };

        MathOperration diff = new MathOperration() {

            @Override
            public int operation(int a, int b) {
                return a - b;
            }
        };

//           MathOperration multi = new MathOperration() {
//               @Override
//               public int operation(int a, int b) {
//                   return 0;
//               }
//           };

        MathOperration mul = (a, b) -> a * b;
        MathOperration sum = (a, b) -> a + b;
        MathOperration division = (a, b) -> a / b;
        MathOperration subtraction = (a, b) -> a - b;
        System.out.println("Multiplication " + mul.operation(4, 6));
        System.out.println();
        System.out.println("Sum : " + sum.operation(7, 9));
        System.out.println();
        System.out.println("Division : " + division.operation(4, 8));
        System.out.println();
        System.out.println("Subtraction : " + subtraction.operation(4, 2));

        Flyable ff = (String s) -> System.out.println(s + " Can fly");
        ff.flying("Tota");

        Consumer<String> printerr = (String s) -> System.out.println(s + " Can print");
        printerr.accept("Hello");

        // MathOperration mm = MathOperration::sum;
        int result = MathOperration.sum(7, 9);
        System.out.println(result);

        Predicate<Integer> Even = (n) -> n % 2 == 0;
        System.out.println(Even.test(5));
        System.out.println(Even.test(6));

        Function<Integer, String> concatInt = (n) -> "Number -" + n;
        System.out.println(concatInt.apply(120));

//        Supplier<Double> getRandomGeneratedValue = ()->Math.random();
        Supplier<Double> getRandomVal = Math::random;
        System.out.println(getRandomVal.get());


        List<String> names = List.of("Udhav", "Sumit", "Srijan");
//             List<String> name=   names.stream()
//                .filter(n -> n.startsWith("S"))
//                .map(String::toUpperCase)
//                .sorted()
//                .collect(Collectors.toList());
//
//
//                System.out.println(name);
//
        List<String> nam = List.of("Udhav", "Sumit", "Srijan");
        names.stream().filter(n -> n.startsWith("U"))
                .map(String::toUpperCase)
                .sorted()
                .forEach(n -> System.out.println(n));


//        Long na = names.stream()
//                .filter(n->n.startsWith("S"))
//                .map(String::toUpperCase)
//                .count();
//
//        System.out.println(nam);
//
//        }

        //Filter even number from list
//        List<Integer> numbers = Arrays.asList(2, 4, 5, 6, 7);
//        List<Integer> evenNumbers = numbers.stream()
//                .filter(n -> n % 2 == 0)
//                .collect(Collectors.toList());
//        System.out.println(evenNumbers);


    }
    }


