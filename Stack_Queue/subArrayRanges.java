// 2104. Sum of Subarray Ranges

class Solution {
    public long subArrayRanges(int[] nums) {
        int[] nse = findNSE(nums);
        int[] psee = findPSEE(nums);

        int[] nge = findNGE(nums);
        int[] pgee = findPGEE(nums);

        int n = nums.length;

        long minsum = 0;
        long maxsum = 0;

        for (int i = 0; i < n; i++) {
            long leftmin = i - psee[i];
            long rightmin = nse[i] - i;

            minsum += leftmin * rightmin * nums[i];

            long leftmax = i - pgee[i];
            long rightmax = nge[i] - i;

            maxsum += leftmax * rightmax * nums[i];
        }

        return maxsum - minsum;
    }

    // Next Smaller Element
    private int[] findNSE(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            int currEle = arr[i];

            while (!st.isEmpty() && arr[st.peek()] >= currEle) {
                st.pop();
            }

            ans[i] = !st.isEmpty() ? st.peek() : n;
            st.push(i);
        }

        return ans;
    }

    // Next Greater Element
    private int[] findNGE(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            int currEle = arr[i];

            while (!st.isEmpty() && arr[st.peek()] <= currEle) {
                st.pop();
            }

            ans[i] = !st.isEmpty() ? st.peek() : n;
            st.push(i);
        }

        return ans;
    }

    // Previous Smaller or Equal Element
    private int[] findPSEE(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            int currEle = arr[i];

            while (!st.isEmpty() && arr[st.peek()] > currEle) {
                st.pop();
            }

            ans[i] = !st.isEmpty() ? st.peek() : -1;
            st.push(i);
        }

        return ans;
    }

    // Previous Greater or Equal Element
    private int[] findPGEE(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < n; i++) {
            int currEle = arr[i];

            while (!st.isEmpty() && arr[st.peek()] < currEle) {
                st.pop();
            }

            ans[i] = !st.isEmpty() ? st.peek() : -1;
            st.push(i);
        }

        return ans;
    }
}
