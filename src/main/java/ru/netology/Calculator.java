package ru.netology;

public class Calculator {
    public int add(int a,int b){
        return  a+b;
    }

    public int divive(int a,int b){
        if(b == 0){
            throw new ArithmeticException("деление на ноль невозможно");
        }
        return  a/b;
    }
}
