class Solution {
      public static int distance(int p1, int p2) {
        // If the points are the same or adjacent, there are 0 elements between them
        if (Math.abs(p2 - p1) <= 1) {
            return 0;
        }
        return Math.abs(p2 - p1) - 1;
    }
    public int trap(int[] height) {
        int pilar1= -1;
        int pilar2=-1;
        int area=0;
        for(int i=0;i<height.length;i++){
           if(height[i]==0) continue;
           if(pilar1>=0 && pilar2==-1 &&  height[pilar1]<=height[i]){
            pilar2 = i;
           }else if(pilar1<0){
            pilar1 = i;
           }

           if(pilar1>=0 && pilar2>0 && pilar1<pilar2 ){
            int minh = Math.min(height[pilar1],height[pilar2]);
            int dis=distance(pilar2,pilar1);     
            area += minh *dis ;
            for(int j=pilar1+1;j<pilar2;j++){
                area-=height[j];
            }
            pilar1 =i;
            pilar2=-1;
           } 

        }
        while(pilar1>=0 && pilar1<height.length-1){
            int maxafter =  pilar1+1;
             for(int j=pilar1+1;j<height.length;j++){
                if(height[j]>=height[maxafter]){
                    maxafter =j;
                }
             }
             if(maxafter>pilar1){
                area += Math.min(height[maxafter],height[pilar1]) * distance(maxafter,pilar1);
             }
             for(int j=pilar1+1;j<maxafter;j++)   area -= height[j];
             pilar1 = maxafter; 
        }     
        return area;
    }
}
