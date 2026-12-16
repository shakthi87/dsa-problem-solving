class Pattern7 {
    public static void main(String[] args) {
      int n=4;
      for(int i=1; i<=n;i++){
        for(int j=n-i+1;j>=1;j--){
          System.out.print(j);
        }
        System.out.println("");
      }
    }
}
/*
4321
321
21
1
*/
