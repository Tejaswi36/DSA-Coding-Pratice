import java.util.Scanner;
class FloorNumArray{
	public static void main(String[] args){
		int[] nums = {2,3,5,9,14,16,18};
		Scanner sc = new Scanner(System.in);
		int target = sc.nextInt();
		System.out.println(findFloor(nums, target));
	}

	public static int findFloor(int[] nums, int target){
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

		return nums[right];
	}
}