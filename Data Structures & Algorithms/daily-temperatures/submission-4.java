class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        List<Integer> list = new ArrayList<>();

        for(int currday = 0; currday < n; currday++) {
            while(!list.isEmpty() && temperatures[currday] > temperatures[list.getLast()]) {
                int prevday = list.removeLast();
                result[prevday] = currday - prevday;
            }
            list.add(currday);
        }
        return result;
    }
}
