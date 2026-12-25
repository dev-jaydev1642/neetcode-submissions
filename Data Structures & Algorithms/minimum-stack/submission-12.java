class MinStack {
    private List<Integer> mainstack;
    private List<Integer> minstack;

    public MinStack() {
        mainstack = new ArrayList<>();
        minstack = new ArrayList<>();
    }
    
    public void push(int val) {
        if(mainstack.isEmpty() || val <= minstack.getLast()) {
            minstack.add(val);
        }
        mainstack.add(val);
    }
    
    public void pop() {
        if(mainstack.isEmpty()) {
            return;
        }
        if(mainstack.getLast().equals(minstack.getLast())) {
            minstack.removeLast();
        }
        mainstack.removeLast();
    }
    
    public int top() {
        return mainstack.getLast();
    }
    
    public int getMin() {
        return minstack.getLast();
    }
}
