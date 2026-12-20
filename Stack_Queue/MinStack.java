// 155. Min Stack

class MinStack {

    private Stack<int[]> entries;

    public MinStack() {
        entries = new Stack<>();
    }
    
    public void push(int value) {
        int currmin = value;
        if(!entries.isEmpty()) {
            currmin = Math.min(value, entries.peek()[1]);
        }
        entries.push(new int[]{value, currmin});
    }
    
    public void pop() {
        entries.pop();
    }
    
    public int top() {
        return entries.peek()[0];
    }
    
    public int getMin() {
        return entries.peek()[1];
    }
}


class MinStack {
    Deque<Long> st;
    long mini;
    public MinStack() {
        st = new ArrayDeque<>();
        mini = 0;
    }
    
    public void push(int value) {
        long val = value;
        if(st.isEmpty()) {
            st.push(val);
            mini = val;
        } else if(value < mini) {
            st.push(2L * val - mini);
            mini = val;
        } else {
            st.push(val);
        }
    }
    
    public void pop() {
        long top = st.pop();
        if(top < mini) {
            mini = 2L * mini - top;
        }
    }
    
    public int top() {
        return (int) Math.max(st.peek(), mini);
    }
    
    public int getMin() {
        return (int)mini;
    }
}
