package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {

        // create Scanner object to take user input
        Scanner keyboard = new Scanner(System.in);

        // this prompts the employee for their name + reads it
        System.out.print("Please enter your name: ");
        String employeeName = keyboard.nextLine();

        // next, employee enters hours worked
        System.out.print("Please enter hours worked: ");
        double hoursWorked = keyboard.nextDouble();

        // finally, ask employee for pay rate
        System.out.print("Please enter pay rate: ");
        double payRate = keyboard.nextDouble();

        // calculate gross (total) pay by multiplying hoursWorked and payRate
        double grossPay = hoursWorked * payRate;

        System.out.printf("Hello,%s,your estimated pay is $%.2f\n", employeeName,grossPay);
    }
}
