class MissingNum0toN{
	public static void main(String[] args){
		int[] nums = {9,6,4,2,3,5,7,0,1};
		System.out.println(finding(nums));
	}

	public static int finding(int[] nums){
		int i = 0;
		while(i < nums.length){
			int element = nums[i];
			if(nums[i] < nums.length && i != element){
				int temp = nums[i];
				nums[i] = nums[element];
				nums[element] = temp;
			}else{
				i++;
			}
		}

		for(int j = 0 ; j < nums.length; j++){
			if(j != nums[j]) return j;
		}

		return -1;
	}
}