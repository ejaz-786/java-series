
// import java.util.ArrayList;
import java.util.*;

public class Test {

    int x = 10;

    public static void main(String[] args) {
        // System.out.println(args);
        // System.out.println(args[0]);
        // System.out.println(args[1]);
        // System.out.println("Hello java world..");

        // datatype - int , char => String , Integer (wrapper)
        int val = 786;
        char ch = 'c';
        // System.out.printf("%d, %c", val, ch);

        String name = "Ejaz";
        Integer age = 20;

        // System.out.println(name);
        // System.out.println(Integer.toString(age));

        // looping

        for (int i = 1; i <= 10; i++) {
            // System.out.println(i);
        }

        // int i = 1;

        // while (i <= 10) {
        // System.out.println('L' + i);
        // i++;
        // }

        // while (i++ <= 10) {
        // System.out.println(i);
        // }

        // while (++i <= 10) {
        // // System.out.println(i);
        // }

        // start pattern

        // int n = 4;
        // char c = '*';

        // for (int i = 0; i < n; i++) {
        // for (int j = 0; j <= i; j++) {
        // System.out.print(c);
        // }
        // System.out.println();
        // }

        // Array and arraylist

        // const arr = []; js
        // int arr[] = {1,2,3} - c/c++

        // int[] arr = { 1, 2, 3, 4 };

        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i]);
        // }

        List<Integer> arr = new ArrayList<>();

        // arr.add(1);
        // arr.add(1);
        // arr.add(1);
        // arr.add(1);
        // arr.add(1);
        // arr.add(1);

        // for (int j = 0; j < arr.size(); j++) {
        // System.out.println(arr.get(j));
        // }
        // System.out.println(arr.size());

        List<String> countrylist = new ArrayList<>();

        // countrylist.add("India");
        // countrylist.add("Bahrin");
        // countrylist.add("united state of america");

        // for (int list = 0; list < countrylist.size(); list++) {
        // System.out.println(countrylist.get(list));
        // }

        // HASHMAP IN
        Map<String, Integer> student = new HashMap<>();
        student.put("Ejaz", 25);
        student.put("Nitish", 27);
        student.put("swarup", 24);

        // iterating..

        // for (Map.Entry<String, Integer> entry : student.entrySet()) {
        // System.out.print(entry.getKey() + "....> ");
        // System.out.println(entry.getValue());
        // }

        // second way
        // student.forEach((key, value) -> {
        // System.out.println("Key: " + key + ", Value: " + value);
        // });

        // int[] evenList = { 2, 4, 6, 8 };

        // for (int value : evenList) {
        // System.out.println(value);
        // }

        // SETS IN JAVA
        // 🔹 Types of Set in Java
        // HashSet → Fast, unordered
        // LinkedHashSet → Insertion order maintain karta hai
        // TreeSet → Sorted order me data rakhta hai

        // Set<String> names = new HashSet<>();
        Set<String> names = new LinkedHashSet<>();

        names.add("Ejaz");
        names.add("nitish");
        names.add("abhay");
        names.add("nitish");
        names.add("swarup");

        // System.out.println(names);

        Set<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(5);
        numbers.add(50);
        numbers.add(90);
        numbers.add(5888);

        System.out.println(numbers);

    }

}