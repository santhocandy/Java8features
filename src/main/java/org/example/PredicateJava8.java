package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class PredicateJava8 {


    public static void main(String[] args) {

        //traditional ways of doing it
        PredicateJava8 predicateJava8 = new PredicateJava8();
        boolean input1 = predicateJava8.strlength("santhosh");
        System.out.println(input1);

        //Using Predicate
        Predicate<String> a = s -> s.length() >= 5;
        System.out.println(a.test("neeraj"));

        //Eligible for Vote
        Predicate<Integer> vote = age -> age >= 18;
        System.out.println(vote.test(15));

        // even or not
        Predicate<Integer> even = en -> en % 2 == 0;
        System.out.println("Even Number = " + even.test(106));
        System.out.println("Even Number = " + even.test(73));

        //Odd or not
        Predicate<Integer> odd = even.negate();
        System.out.println("Odd Number = "+odd.test(128));
        System.out.println("Odd Number = "+odd.test(25));


        // predicate Chaining
        Predicate<Integer> adult = Age -> Age >= 18;
        Predicate<Integer> senior = Age -> Age >= 60;

        Predicate<Integer> adultNotSenior =   adult.and(senior.negate());

        System.out.println("Adult = "+adultNotSenior.test(21));
        System.out.println("Adult = "+adultNotSenior.test(60));


        // Using Lambda and Predicate


        List<Integer> numbers = Arrays.asList(12,16,17,21,24,27);

        Predicate<Integer> Even =  isEven -> isEven % 2 == 0;

        List<Integer>EvenNumber = numbers
                .stream()
                .filter(Even)
                .collect(Collectors.toList());

        System.out.println(EvenNumber);

    }

    public boolean strlength(String str){
        return str.length() >= 5;
    }
}
