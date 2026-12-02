class FirstMissingPosNum{
	public static void main(String[] args){
		int[] nums = {3,4,-1,1};
		System.out.println(findFirstPositive(nums));
	}

	public static int findFirstPositive(int[] nums){
		int i = 0;
		while(i < nums.length){
			int correctIdx = nums[i] - 1;
			if(nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[correctIdx]){
				int temp = nums[i];
				nums[i] = nums[correctIdx];
				nums[correctIdx] = temp;
			}else{
				i++;
			}
		}
		
		for(int j = 0 ; j < nums.length ; j++){
			if(j != nums[j] - 1) return j+1 ;
		}
		return -1;
	}
}