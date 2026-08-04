class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        boolean ans = true;
        for(int i = 0 ; i<nums.length;i++){
            if(set.contains(nums[i])){
                return ans;
            }
            else{
                set.add(nums[i]);
            }
        }
        
        return false;
        
    }
}