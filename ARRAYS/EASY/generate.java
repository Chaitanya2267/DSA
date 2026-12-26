// 118. Pascal's Triangle

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for(int n = 1; n <= numRows; n++) {
            List<Integer> row = new ArrayList<>();
            long ans = 1;
            row.add(1);
            for(int i = 1; i <n; i++) {
                ans *= (n - i);
                ans /= i;
                row.add((int) ans);
            }
            res.add(row);
        }
        return res;
    }
}

/**
public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int n = 1; n <= numRows; n++) {
            List<Integer> row = new ArrayList<>();
            for(int c = 1; c <= n; c++) {
                row.add(nCr(n-1, c-1));
            }
            ans.add(row);
        }
        return ans;
    }
    public int nCr(int n, int r) {
        long res = 1;
        for(int i = 0; i < r; i++) {
            res = res * (n - i);
            res = res / (i + 1);
        }
        return (int) res;
    }
 */
