class Solution {
    public int chalkReplacer(int[] chalk, int k) {
        long sum=0;
        for(int num:chalk){
          sum=sum+num;
        }
        long remaining=k%sum;
        for(int i=0;i<chalk.length;i++){
            if(remaining<chalk[i]){
                return i;
            }
            remaining=remaining-chalk[i];
        }
        return 0;
    }
}