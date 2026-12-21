import java.util.Scanner;

class Main {
    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
      int n=scan.nextInt();
      int sum=0;
      while(n>0){
        int ld=n%10;
        sum=10*sum+ld;
        n=n/10;
      }
      System.out.print(sum);
    }
}
