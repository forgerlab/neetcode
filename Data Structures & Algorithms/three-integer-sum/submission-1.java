class Solution {
        public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>> set = new HashSet<>();

        for(int i=0;i<nums.length-2;i++) {
            int left=i+1;
            int right=nums.length-1;

            while(left<right) {
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == 0) {
                    set.add(List.of(nums[i], nums[left++], nums[right--]));
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return set.stream().toList();
    }
}
