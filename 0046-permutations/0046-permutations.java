class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        fun(nums, new ArrayList<>(), ans, new boolean[nums.length]);
        return ans;
    }
    public void fun(int[] nums, ArrayList<Integer> list, List<List<Integer>> ans, boolean[] used){
        if(list.size() == nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i = 0; i < nums.length; i++){
        if(used[i]) continue;
        // choose
        used[i] = true;
        list.add(nums[i]);
        fun(nums, list, ans, used);
        // bactrack
        list.remove(list.size() - 1);
        used[i] = false;
        }
    }
}