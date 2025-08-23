package chapter2;
/*  
 *  Programa que exibe números de 1 a 4, na mesma linha com cada par adjacente 
 *  separado por um espaço, usando um método println, quatro métodos print e 
 *  um método printf.
*/

public class Adjacent_Numbers {
    public static void main(String[] args) {

        System.out.println("1 2 3 4");

        System.out.print("1 ");
        System.out.print("2 ");
        System.out.print("3 ");
        System.out.print("4");

        System.out.printf("%n%d %d %d %d", 1, 2, 3, 4);
    }
}
