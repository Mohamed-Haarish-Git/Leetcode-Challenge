class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        subseq(candidates, 0, target, ans, new ArrayList<>());
        return ans;
    }
    private void subseq(int[] arr, int index, int target, List<List<Integer>> ans, ArrayList<Integer> list){
        if(index == arr.length){
            if(target == 0){
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        if(arr[index] <= target){
            list.add(arr[index]);
            subseq(arr, index, target-arr[index], ans, list);
            list.remove(list.size() - 1);
        }
        subseq(arr, index+1, target, ans, list);
    }
}