class Solution {
    public int maxArea(int[] height) {
        // if (height.length == 0){
        //     return 0;
        // }
        // int max = 0; 

        // for (int i = 0; i < height.length; i++){
        //     for (int j = i + 1; j < height.length; j++){
        //         int area = Math.min(height[i], height[j]) * (j - i);                
        //         if (area > max){
        //             max = area;
        //         }
        //     }
        // }
        // return max;

        int left = 0; 
        int right = height.length - 1;
        int max = 0; 

        while (left < right){
            int area = Math.min(height[left], height[right]) * (right - left);
           
            max = Math.max(area, max);
            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }
        }
        return max;
    }
}