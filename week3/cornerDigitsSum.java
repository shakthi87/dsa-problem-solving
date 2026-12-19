class Solution {
    public int cornerDigitSum(int n) {
        // code here
        int sum=n%10; 
        int count=0;
        while(n>0){
            if(n==n%10&& count>0){
                sum=sum+n;
            }
            count=count+1;
            n=n/10;
        }
        return sum;
    }
};
