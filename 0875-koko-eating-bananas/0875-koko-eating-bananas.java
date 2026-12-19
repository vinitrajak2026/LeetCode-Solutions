class Solution {
    public int minEatingSpeed(int[] piles, int lim) {
       int l=1;//min 1 banan/hr
       int h=0;//init max=0

       for(int bananas:piles){
        h=Math.max(h,bananas);
       }
       while(l<h){
        int m=l+(h-l)/2;
        int hr=0;
        for(int bananas:piles){
         // Ceiling division: (bananas + mid - 1) / mid
         hr+=(bananas+(long)m-1)/m;   
        }
        if(hr<=lim){//if all eaten at h hr
        h=m;
        }
        else{
            l=m+1;//move right
        }
       }
       return l;
    }
}