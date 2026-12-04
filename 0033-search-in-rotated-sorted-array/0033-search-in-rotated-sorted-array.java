
class Solution {
    public int search(int[] nums, int target) {
        int s = 0;
        int e = nums.length - 1;

        return searchh(nums, target, s, e);
    }

    private int searchh(int[] nums, int target, int s, int e) {

        if (s > e) {
            return -1;
        }

        int m = s + (e - s) / 2;

        if (nums[m] == target) {
            return m;
        }

        // Left half is sorted
        if (nums[s] <= nums[m]) {

            if (target >= nums[s] && target < nums[m]) {
                return searchh(nums, target, s, m - 1);
            } else {
                return searchh(nums, target, m + 1, e);
            }
        }

        // Right half is sorted
        else {

            if (target > nums[m] && target <= nums[e]) {
                return searchh(nums, target, m + 1, e);
            } else {
                return searchh(nums, target, s, m - 1);
            }
        }
    }
}
