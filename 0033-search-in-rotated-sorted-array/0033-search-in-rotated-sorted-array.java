class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {                                    // fix 1
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            boolean leftHalfIsSorted = nums[left] <= nums[mid];    // fix 2

            if (leftHalfIsSorted) {
                boolean isTargetInLeftSorted =
                        nums[left] <= target && target < nums[mid]; // fix 3 + 4
                if (isTargetInLeftSorted) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                boolean isTargetInRightHalf =
                        nums[mid] < target && target <= nums[right]; // fix 4
                if (isTargetInRightHalf) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}