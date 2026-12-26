class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> list = new TreeSet<>();
        for(int arr:bulbs){
            if(!list.add(arr)){
                list.remove(arr);
            }
            else    list.add(arr);
        }
        return new ArrayList<>(list);
    }
}
