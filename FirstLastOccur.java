import java.util.*;
class FirstLastOccur{
	public static void main(String[] args){
		int[] nums = {5,7,7,7,8,8,10};
		int target = 7;
		int[] result;
		if(firstOccur(nums,target) == -1){
			result = new int[] {-1,-1};
		}else{
			result = new int[] {firstOccur(nums,target), lastOccur(nums,target)};
		}

		System.out.println(Arrays.toString(result));
	}

	public static int firstOccur(int[] nums, int target){
		int left = 0;
		int right = nums.length - 1;
		int index = -1;
		while(left <= right){
			int mid = left + (right - left) / 2;
			if(nums[mid] == target){
				index = mid;
				right = mid - 1;
			}else if(nums[mid] < target){
				left = mid + 1;
			}else{
				right = mid - 1;
			}
		}
		return index;
	}

	public static int lastOccur(int[] nums, int target){
		int left = 0;
		int right = nums.length - 1;
		int index = -1;
		while(left <= right){
			int mid = left + (right - left) / 2;
			if(nums[mid] == target){
				index = mid;
				left = mid + 1;
			}else if(nums[mid] < target){
				left = mid + 1;
			}else{
				right = mid - 1;
			}
		}
		return index;
	}

	
}