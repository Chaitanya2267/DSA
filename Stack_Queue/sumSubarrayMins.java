// 907. Sum of Subarray Minimums

class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int mod = 1000000007;
        long ans = 0;

        int[] prevless = new int[n];
        int[] nextless = new int[n];

        Arrays.fill(prevless, -1);
        Arrays.fill(nextless, n);

        Stack<Integer> indices = new Stack<>();

        for(int i = 0; i < n; i++) {
            while(!indices.isEmpty() && arr[indices.peek()] >= arr[i]) {
                indices.pop();
            }
            if(!indices.isEmpty()) {
                prevless[i] = indices.peek();
            }
            indices.push(i);
        }
        indices.clear();

        for(int i = n - 1; i >= 0; i--) {
            while(!indices.isEmpty() && arr[indices.peek()] > arr[i]) {
                indices.pop();
            }
            if(!indices.isEmpty()) {
                nextless[i] = indices.peek();
            }
            indices.push(i);
        }

        for(int i = 0; i < n; i++) {
            long left = i - prevless[i];
            long right = nextless[i] - i;

            ans = (ans + left * right * arr[i]) % mod;
        }

        return (int) ans;
    }
}
