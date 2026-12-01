import java.util.*;
class MajorityElement{
	public static void main(String[] args){
		int[] arr = {2,2,1,1,1,2,2};
		System.out.println(findElement(arr));
	}

	public static int findElement(int[] nums){
		int n = nums.length;
		Map<Integer,Integer> freq = new HashMap<>();
		for(int i = 0 ; i < nums.length ; i++){
			freq.put(nums[i],freq.getOrDefault(nums[i],0) + 1);  
		}
		
		for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            		if (entry.getValue() > n / 2) {
                		return entry.getKey();
            		}
        	}	

		return -1;
		
	}
}