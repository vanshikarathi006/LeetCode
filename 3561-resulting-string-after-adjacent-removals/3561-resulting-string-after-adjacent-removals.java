class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!st.isEmpty()) {
                char top = st.peek();

                // Check whether characters are consecutive
                if (Math.abs(ch - top) == 1 || Math.abs(ch - top) == 25) {
                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder ans = new StringBuilder();

        while (!st.isEmpty()) {
            ans.append(st.pop());
        }

        return ans.reverse().toString();
    }
}