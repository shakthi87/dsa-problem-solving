class Solution {
    static long kthDigit(int a, int b, int k) {
        // code here
        int count=1;
        long res= a;
        for(int i=1;i<b;i++){
            res=res*a;
        }
        long n=res;
        while(n>0){
            long l=n%10;
            if(count==k){
                return l;
            }
            count=count+1;
            n=n/10;
        }
        return 0;
    }
}
