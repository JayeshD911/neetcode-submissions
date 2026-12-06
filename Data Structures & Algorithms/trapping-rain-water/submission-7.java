class Solution {
    public int trap(int[] height) {

        int ans = 0;
        int l = 0;
        int r = height.length - 1;

        int lmax = height[l];
        int rmax = height[r];

        while(l<r){
            if(lmax < rmax){
                l++;
                if(lmax <=  height[l]) lmax = height[l];

                else ans = ans + lmax - height[l];                
            }
            else{
                r--;
                if(rmax <=  height[r]) rmax = height[r];

                else ans = ans + rmax - height[r];
            }
        }
        return ans;

    }
}