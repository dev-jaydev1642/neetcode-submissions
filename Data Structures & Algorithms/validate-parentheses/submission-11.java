class Solution {
    public boolean isValid(String s) {

        List<Character> list = new ArrayList<>();

        for(char c : s.toCharArray()) {
            if(c == '(' || c == '{' || c == '[') {
                list.add(c);
            }
            else if(list.isEmpty()) {
                return false;
            }
            else {
                char currchar = list.removeLast();
                if(c == ')' && currchar != '(') {
                    return false;
                }
                if(c == '}' && currchar != '{') {
                    return false;
                }
                if(c == ']' && currchar != '[') {
                    return false;
                }
            }
        }

        return list.isEmpty();
        
    }
}
