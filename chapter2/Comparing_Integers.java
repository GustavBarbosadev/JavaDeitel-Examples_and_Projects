package chapter2;
/*
 * Programa que solicita o usuário inserir dois inteiros e exibe se o número é maior, menor, igual,
 * diferente, maior ou igual ou menor igual usando a instrução if.
 */

import java.util.Scanner;

public class Comparing_Integers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2;

        System.out.print("Enter the first integer: ");
        num1 = sc.nextInt();

        System.out.print("Enter the second integer: ");
        num2 = sc.nextInt();

        if(num1 == num2) 
            System.out.printf("%d is equal to %d%n", num1, num2);
        if(num1 != num2) 
            System.out.printf("%d is different from %d%n", num1, num2);
        if(num1 > num2)
            System.out.printf("%d is greater than %d%n", num1, num2);
        if(num1 < num2) 
            System.out.printf("%d is less than %d%n", num1, num2);
        if(num1 >= num2) 
            System.out.printf("%d is greater than or equal to %d%n", num1, num2);
        if(num1 <= num2)
            System.out.printf("%d is less than or equal to %d%n", num1, num2);

        sc.close();
    }    
}
