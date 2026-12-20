class Solution {
    public int minStartValue(int[] nums) {
         int n = nums.length;
         int min = 0;

        int[] prefix = new int[n];

        prefix[0] = nums[0];
     min = Math.min(min, prefix[0]);

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
             min = Math.min(min, prefix[i]);
        }

        
        return 1 - min;
    }
}