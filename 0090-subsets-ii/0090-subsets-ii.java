class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        fun(nums, 0, new ArrayList<>(), ans);
        return ans;
    }
    public void fun(int[] nums, int index, ArrayList<Integer> list, List<List<Integer>> ans){
        ans.add(new ArrayList<>(list));
        for(int i = index; i < nums.length; i++){
            if(i > index && nums[i] == nums[i - 1]) continue;
            list.add(nums[i]);
            fun(nums, i+1, list, ans);
            list.remove(list.size() - 1);
        }
    }
}