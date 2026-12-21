class Solution {
    public boolean isPalindrome(int n) {
        // code here
        int sum=0;
        int temp=n;
        while(temp!=0){
            int l=temp%10;
            sum=10*sum+l;
            temp=temp/10;
        }
        return sum==n;
        
    }
}
