class Solution {
    static boolean isPrime(int n) {
        // code here
        if (n <= 1) {
             return false;
        }
        int flag=0;

        for(int i=2;i<n;i++){
            if(n%i==0){
                flag=1;
                break;    
            }
        }
        if(flag==0){
             return true;
        }
        return false;

    }
}
