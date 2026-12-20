// 503. Next Greater Element II

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        for(int i = 0; i < n; i++) {
            for(int j = 1; j < n; j++) {
                int nextInd = (i + j) % n;
                if(nums[nextInd] > nums[i]) {
                    ans[i] = nums[nextInd];
                    break;
                }
            }
        }
        return ans;
    }
}
