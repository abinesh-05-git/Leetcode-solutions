class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new LinkedHashMap<>();
        for(int i = 0;i<arr.length;i++){
            String ch = arr[i];
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(String s : arr){
            if(map.get(s) == 1) k--;
            if(k==0)    return s;
        }
        return "";
    }
}
