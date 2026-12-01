class FindInMountainArray{
	public static void main(String[] args){
		int[] arr = {1,2,3,4,5,3,1};
		int target = 3;
		System.out.println(findTarget(arr, target));
	}

	public static int findTarget(int[] arr, int target){
		int peak = findPeak(arr);
		int result = -1;		
		if(target <= arr[peak]) result = binarySearch(arr, target, 0, peak);
		else  result = binarySearch(arr, target, peak+1, arr.length - 1);

		return result;
		
	}	
	
	public static int binarySearch(int[] arr, int target, int left, int right){
		while(left <= right){
			int mid = left + (right - left) / 2;
			if(arr[mid] < target) left = mid + 1;
			else if(arr[mid] > target) right = mid - 1;
			else return mid; 
		}
		return -1;
	}

	
	public static int findPeak(int[] arr){
		int left = 0;
		int right = arr.length - 1;
		while(left != right){
			int mid = left + (right - left) / 2;
			if(arr[mid] < arr[mid + 1]) left = mid + 1;
			else right = mid;
		}
		return left;
	}
}