class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (stack.length() > 0) {
                char last = stack.charAt(stack.length() - 1);
                if (Math.abs(current - last) == 1 ||
                    Math.abs(current - last) == 25) {

                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }
            stack.append(current);
        }
        return stack.toString();
    }
}