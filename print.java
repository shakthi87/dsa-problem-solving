//Prob 1 : Write a program that takes an integer, then a string, then a char from the user and prints them in the screen.

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        int a = scanner.nextInt();
        String b = scanner.next();
        char c = scanner.next().charAt(0);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
