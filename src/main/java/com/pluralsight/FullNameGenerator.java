package com.pluralsight;

import java.util.Scanner;

public class FullNameGenerator {
    public class FullNameApplication {}
    public static void main(String[] args) {
        Scanner nameScanner = new Scanner(System.in);

        System.out.println("Please enter your first name");
        String name = nameScanner.nextLine().trim();
        System.out.println("please enter your middle name");
String mname = nameScanner.nextLine().trim();
System.out.println("please enter your last name");
String lname = nameScanner.nextLine().trim();
System.out.println(name + ' '+mname +' '+ lname );


    }
}
