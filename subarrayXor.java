class Solution {
    public long subarrayXor(int arr[], int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
               int xor = 0;
               int count = 0;
               map.put(0, 1);
               for (int num : arr) {
                   xor = xor ^ num;
                   int target = xor ^ k;
                   if (map.containsKey(target)) {
                       count += map.get(target);
                   }
                   map.put(xor, map.getOrDefault(xor, 0) + 1);
               }
               return count;
    }
}
