package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream8Java {
    public static void main(String[] args) {


        List<Integer> elements = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        elements.stream().filter(n -> n > 5).forEach(n -> System.out.println(n));

        List<Integer> isEven = Arrays.asList(12, 16, 17, 18, 19, 20, 24, 25, 27, 31, 38, 42, 48, 52, 58, 63, 68, 72, 74, 75, 79, 81);

        List<Integer> evenNumber = isEven.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());

        System.out.println(evenNumber);

        List<Integer> doubltMe = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> evenmap = doubltMe.stream().filter(i -> i % 2 == 0).map(i -> i * i).collect(Collectors.toList());

        System.out.println(evenmap);

        List<Integer> oddmap = doubltMe.stream().filter(i -> i % 2 != 0).map(i -> i * i).collect(Collectors.toList());

        System.out.println(oddmap);


        List<Integer> num = Arrays.asList(1, 2, 3, 4, 5);

        num.forEach(System.out::println);


        List<String> names = List.of("santhosh", "satheesh", "kumar", "anand");

        List<Integer> count =
                names
                        .stream()
                        .map(String::length)
                        .collect(Collectors.toList());
        System.out.println(count);

        long l = names.stream().count();
        System.out.println(l);


        List<Integer> unordered  = List.of(1,6,3,9,5,2,7,8,13,12,17,14,11);
        System.out.println(unordered);
        List<Integer> sorted =
               unordered
                       .stream()
                       .sorted()
                       .collect(Collectors.toList());
        System.out.println(sorted);

        // Natural Sort  vs Comparison

        // Asc vs Desc
        Stream<Integer> desc = unordered.
                stream()
                .sorted((i1, i2) -> i2.compareTo(i1));

        Stream<Integer> asc = unordered.
                stream().
                sorted((i1, i2) -> i1.compareTo(i2));

        System.out.println(desc.toList());
        System.out.println(asc.toList());

        Integer min  =
                unordered
                        .stream()
                        .min((i1,i2) -> i1.compareTo(i2)).get();
        System.out.println(min);

        Integer max =
                unordered
                        .stream()
                        .max((i1,i2) -> i1.compareTo(i2)).get();

        System.out.println(max);



        List<Integer> arrayOfNumber = Arrays.asList(1,6,3,2,8,9,31,34,55,74,58,23,34,12,86,46,78,26,34,39);

        Object[] arr = arrayOfNumber.stream().toArray();

        for(Object o : arr){
            System.out.print(o+" ");
        }


        Stream.of(1,11,111,1111,11111,111111).forEach(System.out::println);


        String[] studentname = {"amaran,aadesh,birat,binesh","coumar"};
        Stream.of(studentname).forEach(System.out::println);


        List<Integer> duplicate = List.of(1,1,2,2,3,4,5,6,7,7,8);

        Set<Integer> set = new HashSet<>(duplicate);
        System.out.println(set);

        List<Integer> removedDuplicate = duplicate.
                stream().
                distinct()
                .collect(Collectors.toList());
        System.out.println(duplicate);
        System.out.println(removedDuplicate);

        List<Integer> largeList =
                Arrays.asList(1,4,2,6,7,8,9,3,1,5,34,35365,4635,245,26,235,5345,563,756,1423,987,13,43,45,7,657,56,75,7,567,56,456,4,56,45646,4,56);


        List<Integer> first15 = largeList
                .stream()
                .limit(15)
                .collect(Collectors.toList());

        System.out.println(first15);
        List<Integer> skip5 = largeList
                .stream()
                .skip(10)
                .collect(Collectors.toList());
        System.out.println(skip5);

        int sum = largeList.stream().reduce(0,Integer::sum);
        System.out.println(sum);

        int product =
                largeList
                        .stream()
                        .skip(largeList.size() - 2)
                        .reduce(1, (a,b) -> a*b);

        System.out.println(product);

        List<List<Integer>> listOfList = List.of(List.of(1,1,2,3,4),List.of(2,3,5,6,7,8));

        System.out.println(listOfList);

        List<Integer> flattened = listOfList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(flattened);
    }
}
