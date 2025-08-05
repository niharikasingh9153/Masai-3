package com.masai.entity;

@FunctionalInterface
public interface MathOperration {
    int operation(int a, int b);
    static int sum(int a, int b){
        return a+b;
    }
}
