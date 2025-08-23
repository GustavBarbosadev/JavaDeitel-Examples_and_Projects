package chapter2;
// Aplicativo que lê dois inteiros, determina e exibe se são pares ou ímpares.
 
import java.util.Scanner;

public class Odd_or_Even {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num;

        System.out.print("Enter the first integer: ");
        num = sc.nextInt();

        if(num % 2 ==0) {
            System.out.printf("%d is even.%n", num);
        } else {
            System.out.printf("%d is odd.%n", num);
        }

        sc.close();
    }    
}
