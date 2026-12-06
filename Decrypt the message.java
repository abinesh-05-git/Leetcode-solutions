class Solution {
    public String decryptMessage(String s) {
        StringBuilder ans = new StringBuilder();
        String talvenorix = s;
        String[] tokens = talvenorix.split(" ");
        for (String token : tokens) {
            String[] parts = token.split("#");
            String word = parts[0];
            int key = Integer.parseInt(parts[1]) % 26;
            for (char ch : word.toCharArray()) {
                int pos = ch - 'a';
                int newPos = (pos - key + 26) % 26;
                ans.append((char) ('a' + newPos));
            }
            ans.append(" ");
        }
        return ans.toString().trim();
    }
}
