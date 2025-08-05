package com.masai.entity;

public class MathOperationDiv implements MathOperration{
    @Override
    public int operation(int a, int b) {
//        try {
//            if(b!=0){
//                return a/b;
//            }
//        }
//        catch (Exception e){
//            System.out.println(e);
//        }
//            return 0;
        return a/b;

    }
}
