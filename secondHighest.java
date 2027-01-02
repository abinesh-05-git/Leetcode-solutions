class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set = new TreeSet<>();
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = ch - '0';
                set.add(num);
            }  
        }
        ArrayList<Integer> list = new ArrayList(set);
        int n = set.size();
        if(n > 1)  return list.get(n-2);
        return -1;
    }
}
