class FindPositionInfinityArray{
	public static void main(String[] args){
		int[] nums = {2,4,6,8,10,12,14,16,18,19,20,22,24,26,28,30};
		int target = 28;
		System.out.println(findPosition(nums, target));
	}

	public static int findPosition(int[] nums, int target){
		int left = 0;
		int right = 1;
		while(nums[right] < target){
			int newleft = right + 1;
			right = right + (right - left + 1) * 2;
			left = newleft;
		}
		
		return binarySearch(nums, target, left, right);
	}

	public static int binarySearch(int[] nums, int target, int left, int right){
		while(left <= right){
			int mid = left + (right - left) / 2;
			if(nums[mid] < target) left = mid + 1;
			else if(nums[mid] > target) right = mid - 1;
			else return mid;
		}

		return -1;
	}
}