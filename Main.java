package org.example;

import java.util.Scanner;

public class Main {
    static void main() {

        class_exercise();

        PrNumber(5);
        Problem_5(3,5);

        PrNumber(6);
        Problem_6();

        PrNumber(7);
        Problem_7();

        PrNumber(8);
        Problem_8();

        PrNumber(9);
        Problem_9();







    }






    public static void PrNumber( int number) {
        System.out.println(number+"-Problem\n");
        System.out.println("-----------------------");
    }
    public static void Problem_5(double side, double height) {
        System.out.println("Enter length of the sides and height of the Equilateral triangle:");
        double area=(Math.sqrt(3) / 4) * side * side;
        double volume=area * height;
        System.out.printf("The area is %.2f%n", area);
        System.out.printf("The volume of prism is %.2f%n", volume);


    }
    public static void Problem_6() {
        Scanner input = new Scanner(System.in);
         double tax_rate = 0.12;
         double tip_rate = 0.18;
        System.out.print("Enter meal:");
        double mealCost = input.nextDouble();
        double tax = mealCost * tax_rate;
        double tip = mealCost * tip_rate;
        double total = mealCost + tax + tip;
        System.out.println("\n--- Meal Cost ---");
        System.out.printf("Meal Cost:    %.2f%n", mealCost);
        System.out.printf("Tax (%d%%):     %.2f%n", (int)(tax_rate * 100), tax);
        System.out.printf("Tip (%d%%):     %.2f%n", (int)(tip_rate * 100), tip);
        System.out.printf("Grand Total:  %.2f%n", total);
    }
    public static void Problem_7(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance: ");
        double distance=input.nextDouble();
        input.nextLine();
        System.out.print("Enter miles per gallon: ");
        double mile_per_gallon=input.nextDouble();
        input.nextLine();
        System.out.print("Enter price per gallon: ");
        double price_per_gallon=input.nextDouble();
        double cost_of_driving=distance/mile_per_gallon*price_per_gallon;
        System.out.printf("The cost of driving is: $%.2f%n",cost_of_driving);

    }
    public static void Problem_8(){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter digits: ");
        int number= input.nextInt();
        int a = number / 1000;
        int b = (number / 100) % 10;
        int c = (number / 10) % 10;
        int d = number % 10;
        int f=a+b+c+d;
        System.out.println(a+"+"+b+"+"+c+"+"+d+"="+f);



    }
    public static void Problem_9(){
        Scanner input=new Scanner(System.in);
        System.out.print("Enter three integers: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();
        int min = Math.min(num1, Math.min(num2, num3));
        int max = Math.max(num1, Math.max(num2, num3));
        int middle = (num1 + num2 + num3) - min - max;

        System.out.println("Sorted: " + min + " " + middle + " " + max);


    }




    public static void class_exercise(){
        System.out.println("--------------------------------");
        System.out.println();
        System.out.println("     Java's Primitive Types");
        System.out.println("     (printf table example)");
        System.out.println();
        System.out.println("--------------------------------");
        System.out.println("| CATEGORY    | NAME    | BITS |");
        System.out.println("--------------------------------");

        System.out.printf("| %-12s| %-8s| %04d |%n", "Floating", "double", 64);
        System.out.printf("| %-12s| %-8s| %04d |%n", "Floating", "float", 32);
        System.out.printf("| %-12s| %-8s| %04d |%n", "Integral", "long", 64);
        System.out.printf("| %-12s| %-8s| %04d |%n", "Integral", "int", 32);
        System.out.printf("| %-12s| %-8s| %04d |%n", "Integral", "char", 16);
        System.out.printf("| %-12s| %-8s| %04d |%n", "Integral", "short", 16);
        System.out.printf("| %-12s| %-8s| %04d |%n", "Integral", "byte", 8);
        System.out.printf("| %-12s| %-8s| %04d |%n", "Boolean", "boolean", 1);
    }




}
