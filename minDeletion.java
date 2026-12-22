class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        List<Integer> lst = new ArrayList<>(map.values());
        Collections.sort(lst);
        int d = map.size() - k;
        if(d<=0)    return 0;
        int ans = 0;
        for(int i = 0;i<d;i++){
            ans+=lst.get(i);
        } 
        return ans;
    }
}
