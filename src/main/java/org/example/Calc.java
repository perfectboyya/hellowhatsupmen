package org.example;

public class Calc {
    public int sum(int a, int b){
        int result;
        result = a + b;
        System.out.printf("сумма равна %d\n", result);
        return result;
    }
    public int subtr(int a, int b){
        int difference;
        difference = a - b;
        System.out.printf("получается %d\n", difference);
        return difference;
    }
}
