class Solution {
    public int minEatingSpeed(int[] piles, int h) {
       
    int max = Arrays.stream(piles).max().getAsInt();
    int min  = Arrays.stream(piles).min().getAsInt(); 

    int i= 1;
    int j= max;
    int ans=0;
    while(i<=j){
        int speed = (i+j)/2;
        long hours =0;
        for(int x=0;x<piles.length;x++){
            hours+=piles[x]/speed;
            if(piles[x]%speed!=0){
                hours+=1;
            }
        }

        if(hours<=h){
            ans = speed;
            j= speed-1;
        }else{
            i=speed+1;
        }

    }
    return ans;
    }
}
