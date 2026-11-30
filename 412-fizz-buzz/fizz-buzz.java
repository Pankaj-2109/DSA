class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> al=new ArrayList<>();
        for(int i=0;i<n;i++){
            if((i+1) % 3==0 && (i+1) %5 ==0 ){
                al.add("FizzBuzz");
            }
            else if((i+1) % 3==0){
                 al.add("Fizz");
            }
            else if((i+1) % 5==0){
                 al.add("Buzz");
            }
            else{
                al.add(String.valueOf(i+1));
            }
        }
        return al;
        
    }
}