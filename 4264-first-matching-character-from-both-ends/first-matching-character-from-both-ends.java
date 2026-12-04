class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        int k=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n - i - 1)){
                k=Math.min(k,i);
            }
            
        }
        return k==Integer.MAX_VALUE? -1:k;
        
    }
}