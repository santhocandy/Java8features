package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Java8 {

    @FunctionalInterface
    interface Operations{
        int apply(int a , int b);
    }

    public static void main(String[] args) {
        List<Integer> arList = new ArrayList<>();
        arList.add(10);
        arList.add(12);
        arList.add(14);

        Stream<Integer> stream = arList.stream();
        stream.forEach(System.out::println);

        System.out.println("The Addition");
        Java8 java = new Java8();
        int result = java.add(5,10);
        System.out.println(result);

        Operations add = (a,b) -> a + b;
        System.out.println(add.apply(5,10));
    }


    public int add(int a , int b){
        return a + b;
    }
}
