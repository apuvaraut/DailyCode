class Solution {
    public boolean primeSubOperation(int[] nums) {
     int prev=0;
     for(int i=0;i<nums.length;i++){
        int prime=0;
        for(int p=2;p<nums[i];p++){
            if(isPrime(p) && nums[i]-p>prev){
                prime=p;
            }
        }
        nums[i]=nums[i]-prime;
        if(nums[i]<=prev){
            return false;
        }
        prev = nums[i];
     }   

return true;

    }

     public static boolean isPrime(int num){
    if(num<2){
        return false;
    }
    for(int i=2;i*i<=num;i++){
        if(num %i==0){
            return false;
        }
    }
    return true;
 }
}