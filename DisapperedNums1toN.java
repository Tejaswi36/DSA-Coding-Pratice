import java.util.*;
class DisapperedNums1toN{
	public static void main(String[] args){
		int[] nums = {4,3,2,7,8,2,3,1};
		List<Integer> result = findNums(nums);
		System.out.println(result);
	}

	public static List<Integer> findNums(int[] nums){
		List<Integer> result = new ArrayList<>();

		int i = 0;
		while(i < nums.length){
			int currentIdx = nums[i] - 1;
			if(nums[i] != nums[currentIdx] ){
				int temp = nums[i];
				nums[i] = nums[currentIdx];
				nums[currentIdx] = temp;
			}else{
				i++;
			}
		}

		for(int j = 0 ; j < nums.length ; j++){
			if(j != nums[j] - 1){
				result.add(j+1);			
			}
		}
		
		return result;
	}
}