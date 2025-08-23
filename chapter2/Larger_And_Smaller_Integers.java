package chapter2;
// Programa que lê 5 inteiros digitados pelo usuário, determina e exibe o maior e o menor inteiro.

import java.util.Scanner;

public class Larger_And_Smaller_Integers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2, num3, num4, num5, larger, smaller;

        System.out.print("Enter the first integer: ");
        num1 = sc.nextInt();

        System.out.print("Enter the second integer: ");
        num2 = sc.nextInt();

        System.out.print("Enter the third integer: ");
        num3 = sc.nextInt();

        System.out.print("Enter the fourth integer: ");
        num4 = sc.nextInt();

        System.out.print("Enter the fifth integer: ");
        num5 = sc.nextInt();

        larger = num1;
        if(num2 >= larger)
            larger = num2;
        if(num3 >= larger)
            larger = num3;
        if(num4 >= larger)
            larger = num4;
        if(num5 >= larger)
        larger = num5;

        smaller = num1;
        if(num2 <= smaller)
            smaller = num2;
        if(num3 <= smaller)
            smaller = num3;
        if(num4 <= smaller)
            smaller = num4;
        if(num5 <= smaller)
            smaller = num5;

        System.out.printf("Larger: %d%n", larger);
        System.out.printf("Smaller: %d%n", smaller);

        
        sc.close();
    }    
}
