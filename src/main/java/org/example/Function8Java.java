package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Function8Java {
    public static void main(String[] args) {

        Function<Integer, Integer> squareMe = i -> i * i;
        System.out.println(squareMe.apply(5));

        Function<Integer, Integer> cubeMe = i -> i * i * i;
        System.out.println(cubeMe.apply(3));

        Function<Integer, Integer> t1 = squareMe.andThen(cubeMe);

        System.out.println(t1.apply(2));

        Function<Integer, Integer> t2 = squareMe.compose(cubeMe);

        System.out.println(t2.apply(3));


        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        Function<Integer, Integer> doubleMe = i -> i * i;

        Stream<Integer> dNumber = numbers
                .stream()
                .map(doubleMe);

        System.out.println(dNumber.toList());

        Function<String, String> trim = String::trim;
        Function<String, String> toUpper = String::toUpperCase;

        Function<String, String> trimAndUpper = trim.andThen(toUpper);

        System.out.println(trimAndUpper.apply(" santhosh "));

        // chaining the Function it can be reduced by the way using trimAndUpper but for understanding i have written
        Function<String,String> clean = trim.andThen(toUpper).andThen(c-> c.replaceAll("\\s+","_"));

        System.out.println(clean.apply(" santhosh kumar "));

    }
}
