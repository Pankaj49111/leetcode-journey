class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1) return nums[0];

        int c1 = robAlt(nums, 0, n-2);
        int c2 = robAlt(nums, 1, n-1);

        return Math.max(c1, c2);
    }

    int robAlt(int[] nums, int l, int r){
        int p1 = 0, p2 = 0;
        for(int i=l; i<=r; i++){
            int take = nums[i] + p2;
            int skip = p1;

            int curr = Math.max(take, skip);
            p2 = p1;
            p1 = curr;
        }
        return p1;
    }
}