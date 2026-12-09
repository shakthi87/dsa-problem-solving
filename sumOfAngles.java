//Prob 2: Write a program to check whether a triangle can be formed with the given values for the angles.

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
       int a= scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        int sumOfAngle = a+b+c;
         System.out.println(sumOfAngle);
        if(sumOfAngle ==180){
            System.out.println("Triangle can be formed");
        }
        else{
            System.out.println("Triangle cannot be formed");
        }
        
    }
}
