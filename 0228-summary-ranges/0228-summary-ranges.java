class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans = new ArrayList<>();
        if (nums.length == 0) {
            return ans;
        }

        int left = 0;
        int right = 1;

        while (right < nums.length) {
            // Fix 1: Check equality with +1 instead of subtraction to prevent integer overflow
            if (nums[right] == nums[right - 1] + 1) {
                right++;
            } else {
                // Add the completed range from left to right - 1
                if (left == right - 1) {
                    ans.add(String.valueOf(nums[left]));
                } else {
                    ans.add(nums[left] + "->" + nums[right - 1]);
                }
                left = right;
                right = left + 1;
            }
        }

        // Fix 2: Flush the final remaining range (also handles 1-element arrays)
        if (left == nums.length - 1) {
            ans.add(String.valueOf(nums[left]));
        } else {
            ans.add(nums[left] + "->" + nums[nums.length - 1]);
        }

        return ans;
    }
}
