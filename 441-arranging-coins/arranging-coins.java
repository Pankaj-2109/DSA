class Solution {
    public int arrangeCoins(int n) {
        int c=0;
        int cnt=0;
        int k=n;
        if(n==1){
            return 1;
        }
        
        for(int i=1;i<n;i++){
            if(k-i>= 0){
                k-=i;
                cnt++;
            }
            else{
                break;

            }


        }
        return cnt;
        
    }
}