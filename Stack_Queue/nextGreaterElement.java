// 496. Next Greater Element I

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        int[] ans = new int[n];
        Arrays.fill(ans, -1);

        for(int i = 0; i < n; i++) {
            boolean found = false;
            for(int j = 0; j< m; j++) { 
                if(nums2[j] == nums1[i]) {
                    found = true;
                } else if(found && nums2[j] > nums1[i]) {
                    ans[i] = nums2[j];
                    break;
                }
            }
        }
        return ans;
    }
}

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n = nums2.length;
        int[] ans = new int[nums1.length];

        Deque<Integer> st = new ArrayDeque<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = n - 1; i >= 0; i--) {
            while(!st.isEmpty() && st.peek() <= nums2[i]) {
                st.pop();
            }
            if(!st.isEmpty()) { map.put(nums2[i], st.peek()); }
            else { map.put(nums2[i], -1); }

            st.push(nums2[i]);
        }

        for(int i = 0; i < nums1.length; i++) {
            ans[i] = map.get(nums1[i]);
        }
        return ans;
    }
}
