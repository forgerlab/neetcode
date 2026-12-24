class Solution {
      public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length-k+1];
        Deque<int[]> dq = new ArrayDeque<>();
        int l=0,r=0,size=0;

        while(r < nums.length) {

            // Remove oldest/expired
            if (!Objects.isNull(dq.peekFirst()) && l > dq.peekFirst()[1]) {
                dq.pollFirst();
            }

            // Remove recent on left which are smaller
            while (!Objects.isNull(dq.peekLast()) && nums[r] > dq.peekLast()[0]) {
               dq.pollLast();
           }
            dq.offer(new int[] {nums[r], r});
            if(size !=k-1) {
                size++;
                r++;
            } else {
                res[l] = dq.peekFirst()[0];
                l++; r++;
            }
        }
        return res;
    }
}
