class Solution {
    public int findMin(int[] arr) {
        int left=0;
        int right = arr.length-1;

        // if(arr[left]<=arr[right]){
        //     return arr[left];
        // }

        while(left<=right){

            // if searching point is already sorted...
             if(arr[left]<=arr[right]){
            return arr[left];
        }
            int mid = ((left+right)/2);
        //  if mid is the inflection point...
            if(mid>0 && arr[mid]<arr[mid-1]){
                return arr[mid];
            }
        // if left half is not sorted....
            if(arr[left]>arr[mid]){
                right=mid-1;
            }else{
                left=mid+1;
            }
        }
        return arr[left];
    }   
    
}