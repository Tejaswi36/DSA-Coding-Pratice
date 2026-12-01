import java.util.Scanner;
class CeilingNumber{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int[] nums = {2,3,5,9,14,16,18};
		int target = sc.nextInt();
		System.out.println(findCeiling(nums,target));
	}

	public static int findCeiling(int[] nums, int target){
		int left = 0;
		int right = nums.length - 1;
		while(left <= right){
			int mid = left + (right - left) / 2;
			if(nums[mid] < target){
				left = mid + 1;
			}else if(nums[mid] > target){
				right = mid - 1;
			}else{
				return nums[mid];
			}
		}

		return nums[left]; 
	}
}