class Solution {
    public int maxProduct(int[] nums) {
        int best = nums[0];
        int min = nums[0];
        int max  = nums[0];

        for(int i=1;i<nums.length;i++){
            int x = nums[i];
            int a = max * x;
            int b = min * x;

            max = Math.max(x, Math.max(a,b));
            min = Math.min(x, Math.min(a,b));

            best = Math.max(best,max);
        }

        return best;
    }
}