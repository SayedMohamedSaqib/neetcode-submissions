class Solution {
    public boolean hasDuplicate(int[] nums) {

        if(nums.length == 0 || nums.length == 1) {
            return false;
        }
        HashSet <Integer> visited = new HashSet<>();
        for(int num : nums) {
            if(visited.contains(num)) {
                return true;
            }

            else{
                visited.add(num);
            }
        }

        return false;
    }
}