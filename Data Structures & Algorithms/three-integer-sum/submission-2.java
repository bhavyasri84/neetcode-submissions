class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();

        Set<List<Integer>> set = new HashSet<>();

        Arrays.sort(nums);
        int num;
        int left;
        int right;
        int target;

        for(int i=0 ; i < nums.length-1 ;i++){
            num = nums[i];
            left = i+1;
            right = nums.length - 1 ;
            if(i > 0 && nums[i] == nums[i-1]) continue;
           
            while(left < right){
                target = nums[i] + nums[left] + nums[right];
                if(target == 0){
                    
                    set.add(List.of(nums[i],nums[left],nums[right]));
                    left ++ ;
                    right --;
                }
                else if(target > 0){
                    right --;
                }
                else{
                    left ++;
                }
            }
        }
        result = set.stream().toList();
        return result;
        
    }
}
