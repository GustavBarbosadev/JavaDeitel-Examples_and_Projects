package chapter2;
/* 
 * Programa que solicita ao usuário inserir dois inteiros, imprima a soma, o produto,
 * a diferença e quociente entre os dois números inseridos.
*/

import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num1, num2, sum, mult, diff, div;

        System.out.print("Enter the first integer: ");
        num1 = sc.nextInt();

        System.out.print("Enter the secont integer: ");
        num2 = sc.nextInt();

        sum = num1 + num2;
        mult = num1 * num2;
        diff = num1 - num2;
        div = num1 / num2;

        System.out.printf("Sum: %d%n", sum);
        System.out.printf("Multiplication : %d%n", mult);
        System.out.printf("Subtraction : %d%n", diff);
        System.out.printf("Division : %d%n", div);

        sc.close();
    }
}
