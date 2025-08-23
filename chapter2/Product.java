package chapter2;
// Programa que calcula o produto de 3 inteiros.

import java.util.Scanner;

public class Product {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int x, y, z, result;

        System.out.print("Enter the first integer: ");
        x = input.nextInt();

        System.out.print("Enter the secont integer: ");
        y = input.nextInt();

        System.out.print("Enter the third integer: ");
        z = input.nextInt();

        result = x * y * z;

        System.out.printf("Product is %d%n", result);

        input.close();
    }
}