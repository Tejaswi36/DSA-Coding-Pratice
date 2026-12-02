import java.util.Arrays;
class CyclicSort{
	public static void main(String[] args){
		int[] nums = {3,5,2,1,4};
		sorting(nums);
		System.out.println(Arrays.toString(nums));
	}

	public static void sorting(int[] nums){
		int i = 0;
		while(i < nums.length){
			int correctIdx = nums[i] - 1;
			if(nums[i] != nums[correctIdx]){
				int temp = nums[i];
				nums[i] = nums[correctIdx];
				nums[correctIdx] = temp;
			}else{
				i++;
			}
		}		
	}
}