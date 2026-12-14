class Solution {
    private void findcombination(int ind,int[] arr,int target, List<List<Integer>> ans,List<Integer> ds){
        int n = arr.length;
        if(ind == n){
            if(target == 0){
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if(arr[ind]<=target){
            ds.add(arr[ind]);
            findcombination(ind,arr,target - arr[ind],ans,ds);
            ds.remove(ds.size()-1);
        }
        findcombination(ind+1,arr,target,ans,ds);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        findcombination(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }
}
