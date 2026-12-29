class Solution {
    public int findDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for(int num : nums){
            if(!seen.add(num)){
                return num;
            }
        }
        return -1;
        
    }
}