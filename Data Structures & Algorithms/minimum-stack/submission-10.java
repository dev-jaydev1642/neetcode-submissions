class MinStack {
    private List<Integer> minstack;
    private List<Integer> mainstack;

    public MinStack() {
        minstack = new ArrayList<>();
        mainstack = new ArrayList<>();
    }

    public void push(int val) {
        if (mainstack.isEmpty() || val <= minstack.getLast()) minstack.add(val);
        mainstack.add(val);
    }

    public void pop() {
        if (mainstack.isEmpty()) return;
        if (mainstack.getLast().equals(minstack.getLast())) minstack.removeLast();
        mainstack.removeLast();
    }

    public int top() { return mainstack.getLast(); }
    
    public int getMin() { return minstack.getLast(); }
}
