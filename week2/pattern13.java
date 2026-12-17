import java.util.Scanner;

class Pattern13 {
    public static void main(String[] args) {
      Scanner scan=new Scanner(System.in);
      int n=scan.nextInt();
      int count=1;
      for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
          System.out.print(count);
            count++;
        }
        System.out.println("");
        
      }
     
    }
}
/*
4
1
23
456
78910

*/
