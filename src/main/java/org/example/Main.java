package org.example;

import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // WAP to calculate the sum of element in the array
        List<Integer> numbers = Arrays.asList(2,4,6,2,7,10,12);

        Optional<Integer> res = numbers.stream().reduce((a, b) -> a+b);
        System.out.println("Sum of the element is: "+res.get());
        System.out.println("------------------------------------------------------------------");

        // WAP to calculate the average of element in the array
        List<Integer> number1 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        double avg = number1.stream().mapToInt(a -> a).average().getAsDouble();
        System.out.println("Average of elements is: "+avg);
        System.out.println("------------------------------------------------------------------");

        // WAP to calculate the squar of each element, filter > 50  and take average of element in the array
        List<Integer> number2 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        double filtered_avg = number2.stream()
                .map(a -> a*a)
                .filter(a -> a > 50)
                .mapToInt(a -> a)
                .average()
                .getAsDouble();
        System.out.println("Average of elements is: "+filtered_avg);
        System.out.println("------------------------------------------------------------------");

        // WAP to filter even and odd element from the array
        List<Integer> number3 = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> evenNumber =  number3.stream()
                .filter(a -> a % 2 == 0).toList();

        List<Integer> oddNumber =  number3.stream()
                .filter(a -> a % 2 != 0).toList();

        System.out.println("Even numbers are: "+evenNumber);
        System.out.println("Odd numbers are: "+oddNumber);
        System.out.println("------------------------------------------------------------------");

        // WAP given array of Integer find the number starting with 2
        // This is very easy
        List<Integer> number4 = Arrays.asList(2,-222,222,345,269,500,234,654,269);

        List<Integer> numberStartWith =  number4.stream()
                .filter(a -> a.toString().startsWith("2"))
                .toList();
        System.out.println("Numbers starting with 2 are: " +numberStartWith);

        // Using String.valueOf and Integer.valueOf

        List<Integer> numberStartWith1 =  number4.stream()
                        .map(String::valueOf)
                                .filter(a -> a.startsWith("2") || a.startsWith("-2"))
                                .map(Integer::valueOf).toList();
        System.out.println("Numbers starting with 2 are: " +numberStartWith1);

        System.out.println("------------------------------------------------------------------");

        // WAP to print a duplicate numbers from the list
        List<Integer> number5 = Arrays.asList(2,1,3,2,5,2,1,6,5,9,8,3,9);

        Set<Integer> duplicateNum = number5.stream()
                .filter(a -> Collections.frequency(number5, a) > 1)
                .collect(Collectors.toSet());

        System.out.println("List of duplicate numbers: " +duplicateNum);

        // Using hashset
        Set<Integer> dupNumber = new HashSet<>();
        Set<Integer> duplicateNum1 = number5.stream()
                        .filter(a -> !dupNumber.add(a)).collect(Collectors.toSet());

        System.out.println("List of duplicate numbers using HashSet: " +duplicateNum1);

        System.out.println("------------------------------------------------------------------");

        // WAP to get MAX and MIN from the array
        List<Integer> number6 = Arrays.asList(2,1,3,5,100,99,56,6,5,9,8,3,9);

        int max = number6.stream().max(Comparator.comparing(Integer::valueOf)).get();
        int min = number6.stream().min(Comparator.comparing(Integer::valueOf)).get();

        System.out.println("MAX: " +max);
        System.out.println("MIN: " +min);

        System.out.println("------------------------------------------------------------------");

        // WAP to sort the array in ASC/DESC

        List<Integer> sortedArray =  number6.stream().sorted().toList();
        List<Integer> sortedDescArray = number6.stream().sorted(Collections.reverseOrder()).toList();

        System.out.println("ASC Sorted Array: " +sortedArray);
        System.out.println("DESC Sorted Array: " +sortedDescArray);

        System.out.println("------------------------------------------------------------------");

        // WAP given array of integer get first k=5 element and return its sum

        Optional<Integer> sum = number6.stream().limit(5).reduce((a, b) -> a + b);
        System.out.println("Sum of first 5 elements is: "+sum.get());

        System.out.println("------------------------------------------------------------------");

        // WAP given array of integer get sum of element after k element and return its sum

        Optional<Integer> sumAfterKthElement = number6.stream().skip(5).reduce((a, b) -> a + b);
        System.out.println("Sum after 5 elements is: "+sumAfterKthElement.get());

        System.out.println("------------------------------------------------------------------");

        // WAP to find second highest and lowest from the array
        List<Integer> number7 = Arrays.asList(2,1,3,5,109,99,56,6,5,9,8,3,9);

        int secondHighest = number7.stream()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .max(Comparator.comparing(Integer::valueOf))
                .get();

        // Easy way using findFirst()
        int secondHighest1 = number7.stream()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .get();

        int secondLowest = number7.stream()
                .sorted()
                .skip(1)
                .min(Comparator.comparing(Integer::valueOf))
                .get();

        // Easy way using findFirst()
        int secondLowest1 = number7.stream()
                .sorted()
                .skip(1)
                .findFirst()
                .get();

        System.out.println("Second Highest: " +secondHighest);
        System.out.println("Second Lowest: " +secondLowest);

        System.out.println("Second Highest Using findFirst(): " +secondHighest1);
        System.out.println("Second Lowest Using findFirst(): " +secondLowest1);

        System.out.println("------------------------------------------------------------------");

        // WAP to find second highest and lowest from the array having duplicate elements
        List<Integer> number8 = Arrays.asList(2,1,3,2,5,2,100,99,56,1,6,5,9,8,3,9);

        // Easy way using findFirst()
        int secondHst = number7.stream()
                .sorted(Collections.reverseOrder())
                .distinct()
                .skip(1)
                .findFirst()
                .get();

        // Easy way using findFirst()
        int secondLst = number7.stream()
                .sorted()
                .distinct()
                .skip(1)
                .findFirst()
                .get();

        System.out.println("Second Highest in duplicated element array: " +secondHst);
        System.out.println("Second Lowest in duplicated element array: " +secondLst);

        System.out.println("------------------------------------------------------------------");
    }
}