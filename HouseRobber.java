class HouseRobber{
	public static void main(String[] args){
		int[] nums = {2,1,3,5};
		System.out.println(rob(nums));
	}

	public static int rob(int[] nums){
		if(nums.length == 1) return nums[0];

		int first = nums[0];
		int second = Math.max(nums[0],nums[1]);

		for(int i = 2; i < nums.length; i++){
			int current = Math.max(second, first+nums[i]);

			first = second;
			second = current;
		}
		
		return second;		
	}
}