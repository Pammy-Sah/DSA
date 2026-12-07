class Solution {
    public boolean hasEvenDigit(int nums){
        int digitCount =0;
        while(nums!=0){
            nums=nums/10;
            digitCount++;
        }
        return digitCount%2==0;
    }
    public int findNumbers(int[] nums) {
        int evenCount=0;
        for(int i=0;i<nums.length;i++){
            if(hasEvenDigit(nums[i])){
                evenCount++;
            }
        }
        return evenCount;
        
    }
}