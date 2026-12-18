import java.util.Scanner;

class Main {
    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
      int n=scan.nextInt();
     while(n>0){
       int ld=n%10;
       System.out.println(ld);
       n=n/10;
     }
     
    }
}
