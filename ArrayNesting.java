import java.util.*;
class ArrayNesting{
	public static void main(String[] args){
		int[] nums = {5,4,0,3,1,6,2};
		System.out.println(bruteForce(nums));
		System.out.println(usingCycle(nums));
	}

	public static int bruteForce(int[] nums){
		int maxLength = 0;
		for(int i = 0 ; i < nums.length ; i++){
			Set<Integer> nest = new HashSet<>();
			int current = i;
			while(!nest.contains(current)){
				nest.add(current);
				current = nums[current];
			}
			maxLength = Math.max(maxLength, nest.size());
		}

		return maxLength;
	}

	public static int usingCycle(int[] nums){
		int maxLength = 0;
		for(int i = 0; i < nums.length ; i++){
			int count = 0;
			int current = i;
			while(nums[current] != -1){
				int nextIdx = nums[current];
				nums[current] = -1;
				current = nextIdx;
				count++;	
			}
			maxLength = Math.max(maxLength, count);
		}
		return maxLength;
	}
}