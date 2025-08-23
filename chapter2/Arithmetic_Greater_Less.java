package chapter2;
/* 
 * Programa que solicita o usuário inserir três números, exiba a soma, média, produto 
 * e os números menores e maiores.
*/

import java.util.Scanner;

public class Arithmetic_Greater_Less {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2, num3, sum, average, mult;

        System.out.print("Enter the first integer: ");
        num1 = sc.nextInt();

        System.out.print("Enter the secont integer: ");
        num2 = sc.nextInt();

        System.out.print("Enter the third integer: ");
        num3 = sc.nextInt();

        sum = num1 + num2 + num3;
        average = sum / 3;
        mult = num1 * num2 * num3;

        System.out.printf("Sum: %d%n", sum);
        System.out.printf("Average: %d%n", average);
        System.out.printf("Product: %d%n", mult);
        if (num1 > num2 && num1 > num3) 
           System.out.printf("Largest: %d%n", num1);
        if (num2 > num1 && num2 > num3)
           System.out.printf("Largest: %d%n", num2);
        if (num3 > num1 && num3 > num2)
           System.out.printf("Largest: %d%n", num3);

        if (num1 < num2 && num1 < num3) 
           System.out.printf("Smallest: %d%n", num1);
        if (num2 < num1 && num2 < num3)
           System.out.printf("Smallest: %d%n", num2);
        if (num3 < num1 && num3 < num2)
           System.out.printf("Smallest: %d%n", num3);

        sc.close();
    }
}
