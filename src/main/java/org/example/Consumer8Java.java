package org.example;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class Consumer8Java {
    public static void main(String[] args) {

        Consumer<Integer> consumer = i -> System.out.println("hello");

        consumer.accept(5);

        Consumer<Integer> csquare = i -> System.out.println(i * i);

        csquare.accept(5);


        Consumer<String> name = n -> System.out.println("My name is "+n);

        name.accept("santhoshkumar");

        Consumer<String> greet = g -> System.out.println("Hello good morning "+g);

        Consumer<String> combine = name.andThen(greet);

        combine.accept("santhoshkumar");

        List<String> names = List.of("santhosh","Micheal","Lincoln");

        Consumer<String> n = identity -> System.out.println("Name : "+ identity);

        names.forEach(n);

        // Using Predicate and the Consumer

        List<Integer> numbers = List.of(1,2,3,4,5,6,7);

        numbers
                .stream()
                .filter(i -> i % 2 == 0)
                .forEach(i -> System.out.println("Even Numbers : "+i));




        Consumer<Integer> cube = c -> System.out.println(c * c * c);

        Consumer<Integer> operation1 = csquare.andThen(cube);

        operation1.accept(5);



    }
}
