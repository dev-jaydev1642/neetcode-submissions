class Solution {
    public boolean isValid(String s) {
        if (s == null || s.length() == 0) return false;

        List<Character> list = new ArrayList<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') list.add(c);
            else {
                if (list.isEmpty()) return false;
                char currChar = list.removeLast();
                if (c == ')' && currChar != '(') return false;
                if (c == '}' && currChar != '{') return false;
                if (c == ']' && currChar != '[') return false;
            }
        }

        return list.isEmpty();
    }
}
