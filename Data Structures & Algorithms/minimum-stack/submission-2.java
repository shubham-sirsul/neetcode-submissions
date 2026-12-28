class MinStack {
     int arr[] ;
     int min[] ;
     int pointer;
     
    public MinStack() {
       arr = new int[3000];
       min = new int[3000];  
       pointer = 0;
    }

    private  void refresh(int arr[], int min[]){
        int al = arr.length;
        int  arr1[] = new int [al*2];
        int  min1[] = new int [al*2];
        for(int i=0;i<al;i++){
            arr1[i] = arr[i];
            min1[i] = min[i];
        }

        this.arr = arr1;
        this.min = min1;
    }
    
    public void push(int val) {
        if(pointer>arr.length-1){
            refresh(arr,min);
        }
       arr[pointer] = val;
        if (pointer == 0) {
            min[pointer] = val;
        } else {
            min[pointer] = Math.min(val, min[pointer - 1]);
        }
        pointer++;
    }
    
    public void pop() {
        pointer--;
    }
    
    public int top() {
        return arr[pointer-1];
    }
    
    public int getMin() {
        if(min.length==0) return 0;
        return min[pointer-1];
    }
}
