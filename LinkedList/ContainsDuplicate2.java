class ContainsDuplicate2 {
	public static void main(String[] args){
		int[] nums = {1,2,3s};
		int k = 3;
		System.out.println(containsNearbyDuplicate(nums,k));
	}

	public static boolean containsNearbyDuplicate(int[] nums, int k){
		for(int i = 0 ; i < nums.length ; i++){
			for(int j = i+1; j < nums.length ; j++){
				if(nums[i] == nums[j] && Math.abs(i-j) <=k){
					return true;
				}
			}
		}
		return false;		
	}

}