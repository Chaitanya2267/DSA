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
