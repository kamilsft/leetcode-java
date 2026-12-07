class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // O(m + n) solution
    //     int m = nums1.length;
    //     int n = nums2.length;

    //     int[] merged = new int[m + n];
    //     int i = 0;
    //     int j = 0; 
    //     int k = 0; 

    //     while (i < m && j < n){
    //         if (nums1[i] < nums2[j]){
    //             merged[k] = nums1[i];
    //             i++;
    //         }else{
    //             merged[k] = nums2[j];
    //             j++;
    //         }
    //         k++;
    //     }
    //     // adding leftover elements to the merged list
    //     while(i < m){
    //         merged[k] = nums1[i];
    //         i++;
    //         k++;
    //     }
    //     while(j < n){
    //         merged[k] = nums2[j];
    //         j++;
    //         k++;
    //     }
    //     // find the median 
    //     int total = m + n; 
    //     if (total % 2 == 0){
    //         return (merged[total / 2 - 1] + merged[total / 2]) / 2.0;
    //     }else{
    //         return merged[total / 2];
    //     }
    // }

        int m = nums1.length;
        int n = nums2.length;

        // Always perform binary search on the smaller array
        if (m > n) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int low = 0;
        int high = m;
        int half = (m + n + 1) / 2;

        while (low <= high) {
            int i = (low + high) / 2;
            int j = half - i;

            int left1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int right1 = (i == m) ? Integer.MAX_VALUE : nums1[i];

            int left2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int right2 = (j == n) ? Integer.MAX_VALUE : nums2[j];

            // Correct partition
            if (left1 <= right2 && left2 <= right1) {

                if ((m + n) % 2 == 0) {
                    return ((double) Math.max(left1, left2)
                            + Math.min(right1, right2)) / 2.0;
                }

                return Math.max(left1, left2);
            }

            // Too many elements from nums1
            else if (left1 > right2) {
                high = i - 1;
            }

            // Too few elements from nums1
            else {
                low = i + 1;
            }
        }

        return 0.0;
    }
}
