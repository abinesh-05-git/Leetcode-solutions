class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for (char[] pair : mappings) {
            char oldChar = pair[0];
            char newChar = pair[1];
            if (!map.containsKey(oldChar)) {
                map.put(oldChar, new HashSet<>());
            }
            map.get(oldChar).add(newChar);
        }
        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char oldChar = sub.charAt(j);
                char newChar = s.charAt(i + j);

                if (oldChar == newChar) {
                    continue;
                }
                if (!map.containsKey(oldChar) ||
                    !map.get(oldChar).contains(newChar)) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }
}
