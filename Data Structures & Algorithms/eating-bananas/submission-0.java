class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1 ; //min number of bananas to eat in an hour
        int right = 0; //max speed, to be set below

        for(int i : piles) right = Math.max(right, i); //worst speed = biggest pile to be eaten in an hour, other piles can be eaten easily.
        while(left < right){
            int mid = left + (right-left)/2;

            if(canEat(piles, h, mid)) right = mid;
            else left = mid+1;
        }
        return left;
    }

    static boolean canEat(int[] piles, int h, int speed){
        long hours = 0;

        for(int pile : piles){
            hours += (pile - 1)/speed + 1;
        }
        return h >= hours;
    }
}
