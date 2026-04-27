package org.example;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //Take in an age from the user
        System.out.println("Enter your age:");
        int age = input.nextInt();
        //Calculate the years left until they are 100 years old.
        int yearsLeft = (100 - age);
        System.out.println("You have " + yearsLeft + " years until you turn 100.");

    }
}