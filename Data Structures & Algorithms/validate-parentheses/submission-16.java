class Solution {
    public boolean isValid(String s) {
        if (s == null || s.length() == 0) return false;
        
        List<Character> list = new ArrayList<>();

        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') list.add(ch);
            else {
                if (list.isEmpty()) return false;
                char currChar = list.removeLast();
                if (ch == ')' && currChar != '(') return false;
                if (ch == '}' && currChar != '{') return false;
                if (ch == ']' && currChar != '[') return false;
            }
        }

        return list.isEmpty();
    }
}
