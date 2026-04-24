package com.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.List.of;


// This class is about stream basics
public class StreamBasics {
    public static void main(String[] args) {
        // From a list
        System.out.println("----------------------------------------");
        System.out.println("Creating stream from a list");
        List<String> names = List.of("Alice", "Bob", "Charlie");
        names.forEach(System.out::println); // Terminal operation forEach

        // From an array
        System.out.println("----------------------------------------");
        System.out.println("Creating stream from an array");
        Stream.of("Apple", "Banana", "Cherry")
                .forEach(System.out::println);

        // Generate infinite stream (Limit to prevent infinite loop)
        System.out.println("----------------------------------------");
        System.out.println("Generate infinite stream (Limit to prevent infinite loop)");
        Stream<Integer> infiniteStream = Stream.iterate(1, n -> n + 1).limit(5);
        infiniteStream.forEach(System.out::println);

        // Create a stream from an array of integers and print only even numbers
        System.out.println("----------------------------------------");
        System.out.println("Create a stream from an array of integers and print only the even numbers");
        Stream.iterate(0, n -> n + 1)
                .limit(10)
                .filter(n -> n%2 == 0)
                .forEach(System.out::println);

        System.out.println("--------------------- Intermediate operations ---------------------");
        List<String> names2 = of("Alice", "Bob", "Charlie", "Anna");

        // Filter names starting with 'A' using filter()
        System.out.println("Filter names starting with A using filter");
        names2.stream()
                .filter(name -> name.startsWith("A"))
                .forEach(System.out::println); // Prints Alice, Anna

        // Transform elements using map() function
        System.out.println("Transform elements using map() function");
        names2.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        // Filter a list of integers to keep only odd numbers
        System.out.println("Filter a list of integers to keep only odd numbers");
        Stream.iterate(0, n -> n + 1)
                .limit(10)
                .filter(n -> n % 2 != 0)
                .toList()
                .forEach(System.out::println);

        // Multiply each number by 2 and print the result
        System.out.println("Multiply each number by 2 and print the result");
        Stream.iterate(1, n -> n + 1)
                .limit(10)
                .map(n -> n * 2)
                .forEach(System.out::println);


        System.out.println("--------------------- Terminal operations ---------------------");
        System.out.println("Collect elements into a new collection");
        List<String> names3 = of("Alice", "Bob", "Charlie");

        // Collect names to a new list
        System.out.println("Collect names that starts with 'A' to a new list");
        List<String> filteredNames3 = names3.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList());
        System.out.println(filteredNames3);

        // Perform a reduction operation, such as summing numbers
        System.out.println("Sum all numbers from a list");
        int sum = Stream.iterate(1, n -> n + 1)
                .limit(10)
                .reduce(0, Integer::sum);
        System.out.println(sum);

        // Find the product of all integers in a list using reduce()
        System.out.println("Find the product of all the integers in a list using reduce()");
        Integer productOfArray = Stream.iterate(0, n -> n + 1)
                .limit(10)
                .reduce(1, (a, b) -> a * b);
        System.out.println(productOfArray);

        // Collect strings from a list that are longer than 4 characters into a new list.
        System.out.println("Collect strings from a list that are longer than 4 characters into a new list");

        List<String> names4 = of("Alice", "Bob", "Charlie");
        List<String> nameWith4Characters = names4.stream()
                .filter(name -> name.length() > 4)
                .toList();
        System.out.println(nameWith4Characters);


        System.out.println("------------------------------------Advanced Stream operations ------------------------------------");
        System.out.println("Sort elements in natural or custom order");
        List<Integer> numbers = of(5, 4, 3, 6, 1);
        System.out.println("Given numbers: "+ numbers);
        // Sort numbers in ascending orders
        List<Integer> ascSortedList = numbers.stream()
                .sorted()
                .toList();
        System.out.println(ascSortedList);

        System.out.println("------------------------------------FlatMap operations------------------------------------");
        List<List<String>> nestedList = of(
                of("a", "b"),
                of("c", "d"),
                of("e", "f")
        );
        System.out.println("Nested list: " + nestedList);

        // Flatten nested lists
        System.out.println("Flattens nested list");
        List<String> flattenedList = nestedList.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println("Flattened list: " + flattenedList);

        // Flatten a list of integer lists and calculate sum of all integers
        System.out.println("Flatten a list of integer lists and calculate sum of all integers");
        List<List<Integer>> nestedListOfNumber = new ArrayList<>();
        for (int i = 0; i < 3; i++) {
            List<Integer> nestedNumberList = Stream.iterate(1, n -> n + 1)
                    .limit(3)
                    .toList();
            nestedListOfNumber.add(nestedNumberList);
        }
        System.out.println("NestedNumberList: " + nestedListOfNumber);

        List<Integer> flattenedNumberList = nestedListOfNumber.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println(flattenedNumberList);

        // Sort a list of strings in reverse order
        List<String> names5 = of("Alice", "Charlie", "Bob");
        System.out.println("Unsorted names list: " + names5);
        List<String> reverseOrderedNames5 = names5.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Reverse ordered names list: " + reverseOrderedNames5);

        System.out.println("-------------------Parallel Streams ----------------------------");
        IntStream.range(1, 10)
                .parallel() // Process in parallel
                .forEach(System.out::println);
    }
}
