/**
 *  Java program to search for an element in a LinkedList.
 */

package com.mylists;

import java.util.LinkedList;
import java.util.List;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating an instance of LinkedList.
        List<Integer> myList = new LinkedList<>();

        // Adding elements to myList.
        myList.add(3);
        myList.add(1);
        myList.add(6);
        myList.add(1);
        myList.add(11);
        myList.add(62);
        myList.add(30);
        myList.add(16);
        myList.add(11);
        myList.add(16);
        myList.add(11);

        // Printing myList to console.
        System.out.println(myList);

        // Checking if there is an element 11.
        System.out.println("Is there an element 11: " + myList.contains(11));

        // Checking if there is an element 12.
        System.out.println("Is there an element 12: " + myList.contains(12));

        // Checking if there is an element 30.
        System.out.println("Is there an element 30: " + myList.contains(30));

        // Checking if there is an element 31.
        System.out.println("Is there an element 31: " + myList.contains(31));

        // Checking if there is an element 17.
        System.out.println("Is there an element 17: " + myList.contains(17));

        // Checking if there is an element 1.
        System.out.println("Is there an element 1: " + myList.contains(1));

        // Checking if there is an element 62.
        System.out.println("Is there an element 62: " + myList.contains(62));

    }
}