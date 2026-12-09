/*
Prob 3:
Write a program to get firstName and lastName and n as input and print fullName that is firstName+lastName for n times.

Input
Nandy
Raja
5

Expected output:
NandyRaja
NandyRaja
NandyRaja
NandyRaja
NandyRaja
Explanation - Nandy is the firstName, Raja is the lastName and n is 5, so the expected output has NandyRaja printed 5 times.
*/

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
      Scanner scan= new Scanner(System.in);
      System.out.println("Enter x:");
      int x=scan.nextInt();
      System.out.println("Enter first name:");
      String a= scan.next();
      System.out.println("Enter last name:");
      String b= scan.next();
    
      for(int i=0;i<=x;i++){
        System.out.println(a+b);
      }
      
    }
}

    
