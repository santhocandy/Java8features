package org.example;

import java.sql.SQLOutput;
import java.util.Date;
import java.util.function.Supplier;

public class Supplier8Java {
    public static void main(String[] args) {

        Supplier<Date> print = () -> new Date();
        System.out.println(print.get());

        Supplier<Integer> value = () -> Integer.MIN_VALUE;
        System.out.println(value.get());

        Supplier<Integer> random = () -> (int) (Math.random() * 100);

        System.out.println(random.get());


        Supplier<String> name = () -> "Hello , santhosh";

        System.out.println(name.get());

        Supplier<String> lazy = () -> {
            System.out.println("HEY Lazy output");
            return "hello";
        };

        System.out.println(lazy.get());

        System.out.println(lazy.get());

        System.out.println(lazy.get());

    }
}
