class NumArray {
    private int[] arr;
    public NumArray(int[] nums) {
        int n=nums.length;
        int sum=0;
        arr=new int[n];
        for(int i=0;i<n;i++){
            sum=sum+nums[i];
            arr[i]=sum;
        }
    }
    
    public int sumRange(int left, int right) {
        if(left==0){
            return arr[right];
        }
        return arr[right]-arr[left-1];
    }
}
