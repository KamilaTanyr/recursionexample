package org.example;


public class Main {


    public static void main(String[] args) {

        System.out.println(sumOfSquarePositiveNumbersTillN(4));
    }
    public static int sumOfSquarePositiveNumbersTillN(int num){
        if(num==1) return 1;
        return sumOfSquarePositiveNumbersTillN(num-1)+ num*num;

    }
}