package chapter2;
// Programa que lê dois inteiros, determina se o primeiro é múltiplo do segundo e exibe o resultado.

import java.util.Scanner;

public class Multiple {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2;

        System.out.print("Enter the first integer: ");
        num1 = sc.nextInt();

        System.out.print("Enter the second integer: ");
        num2 = sc.nextInt();

        if(num1 % num2 == 0) {
            System.out.printf("%d is multiple of %d%n", num1, num2);
        } else {
            System.out.printf("%d is not multiple of %d%n", num1, num2);
        }

        sc.close();
    }    
}
