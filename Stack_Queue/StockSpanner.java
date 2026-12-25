// 901. Online Stock Span

class StockSpanner {
    Stack<int[]> st;
    int ind;

    public StockSpanner() {
        st = new Stack<>();
        ind = -1;
    }

    public int next(int price) {
        ind++;

        while (!st.isEmpty() && st.peek()[1] <= price) {
            st.pop();
        }

        int ans = ind - (st.isEmpty() ? -1 : st.peek()[0]);

        st.push(new int[]{ind, price});

        return ans;
    }
}

class StockSpanner {
    Stack<Integer> indices;
    ArrayList<Integer> prices;

    public StockSpanner() {
        indices = new Stack<>();
        prices = new ArrayList<>();
    }

    public int next(int price) {
        int currentDay = prices.size();
        prices.add(price);

        while (!indices.empty() && prices.get(indices.peek()) <= price) {
            indices.pop();
        }

        int span;

        if (indices.empty()) { span = currentDay + 1; }
        else { span = currentDay - indices.peek(); }

        indices.push(currentDay);

        return span;
    }
}
