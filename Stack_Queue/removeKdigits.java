// 402. Remove K Digits

class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> digits = new Stack<>();
        int rem = k;

        for(char digit : num.toCharArray()) {
            while(rem > 0 && !digits.isEmpty() && digits.peek() > digit) {
                digits.pop();
                rem--;
            }
            digits.push(digit);
        }

        while(rem > 0 && !digits.isEmpty()) {
            digits.pop();
            rem--;
        }

        StringBuilder res = new StringBuilder();
        while(!digits.isEmpty()) {
            res.append(digits.pop());
        }
        res.reverse();

        int start = 0;
        while(start < res.length() && res.charAt(start) == '0') {
            start++;
        }
        if(start == res.length()) {
            return "0";
        }

        return res.substring(start);
    }
}
