class DupNum1toN{
	public static void main(String[] args){
		int[] nums = {3,3,3,3,3};
		System.out.println(findDuplicateNum(nums));
	}

	public static int findDuplicateNum(int[] nums){
		int i = 0;
		while(i < nums.length){
			int currentIdx = nums[i] - 1;
			if(nums[i] != nums[currentIdx]){
				int temp = nums[i];
				nums[i] = nums[currentIdx];
				nums[currentIdx] = temp;
			}else{
				i++;
			}
		}
		for(int j = 0; j < nums.length; j++){
			if(j != nums[j] - 1) return nums[j];
		}
		return -1;
	}
}