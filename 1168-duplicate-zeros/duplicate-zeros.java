class Solution {
    public void duplicateZeros(int[] arr) {
        int des[] = new int [arr.length];
        int s=0;
        int d=0;

        while(s<arr.length){
            if(arr[s]==0){
                if(d<arr.length){
                    des[d]=0;
                }
               
                d+=1;
                if(d<arr.length){
                    des[d]=0;
                }
                
            }else{
                if(d<arr.length){
                    des[d]=arr[s];
                }
    
            }
            s+=1;
            d+=1;
        }
        for(int i=0;i<arr.length;i++){
            arr[i]=des[i];
        }
    }
}