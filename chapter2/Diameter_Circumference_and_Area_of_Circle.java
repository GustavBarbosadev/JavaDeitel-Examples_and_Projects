package chapter2;
// Programa que recebe o valor do raio de um círculo e calcula seu diâmetro, circunferência e área

import java.util.Scanner;

public class Diameter_Circumference_and_Area_of_Circle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int radius;
        
        System.out.print("Enter the radius of the circle: ");
        radius = sc.nextInt();

        System.out.printf("Diameter: %d%n", 2 * radius);
        System.out.printf("Circumference: %f%n", 2 * Math.PI * radius);
        System.out.printf("Area: %f%n", Math.PI * (radius * radius));

        sc.close();
    }
}
