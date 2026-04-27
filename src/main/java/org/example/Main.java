package org.example;

import java.util.Scanner;

public class Main{
    public static void main(String[] org){
Scanner scanner = new Scanner(System.in);
// creating user name
        System.out.print("Enter Your Name: ");
        String name = scanner.nextLine();

//Enter The  user age
        System.out.print("Enter The Age: ");
int age = scanner.nextInt();
// calculate remaining age
        if (age > 100){
            System.out.print("You already passed 100!");
        } else if(age == 100) {
            System.out.print("You reached 100!");

        }else {
            int remaining = 100 - age;
            System.out.println("You Have Remaining Age: " + remaining);
        }

    }
}