import java.util.*;

class GetIndexsFirstLast {
    public static int[] searchRange(int[] nums, int target) {
	int[] result = new int[2];
	int firstRef = -1;
	int lastRef = -1;
        for(int i = 0 ; i < nums.length ; i++){
		if(nums[i] == target){
			firstRef = i;
			break;
		}
	}
	for(int i = nums.length - 1 ; i > firstRef ; i--){
		if(nums[i] == target){
			lastRef = i;
			break;
		}
	}

	result[0] = firstRef;
	result[1] = lastRef;

	return result;
    }
	public static void main(String[] args){
		int[] nums = {5,7,7,8,8,10};
		int target = 8;
		int[] result = searchRange(nums,target);
		System.out.println(Arrays.toString(result));
	}
}