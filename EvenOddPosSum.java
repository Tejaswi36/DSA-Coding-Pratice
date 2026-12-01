
public class EvenOddPosSum{

	public static void main(String[] args){

		int n = 7;
		int[] arr = {1, 8, 0, 2, 3, 5, 6};

		System.out.println(secondLargestSum(n,arr));
	}
	
	public static int secondLargestSum(int n , int[] arr){
		
		int largestEven = Integer.MIN_VALUE;
		int secLargestEven = Integer.MIN_VALUE;

		int largestOdd = Integer.MIN_VALUE;
		int secLargestOdd = Integer.MIN_VALUE;

		for(int i = 0 ; i < n ; i++){
		
			if(i % 2 == 0){
				if(arr[i] > largestEven){
					secLargestEven = largestEven;
					largestEven = arr[i];
				}else if(arr[i] > secLargestEven && arr[i] != largestEven){
					secLargestEven = arr[i];
				}
			}else{
				if(arr[i] > largestOdd){
					secLargestOdd = largestOdd;
					largestOdd = arr[i];
				}else if(arr[i] > secLargestOdd && arr[i] != largestOdd){
					secLargestOdd = arr[i];
				}
			}
		}

		return secLargestEven + secLargestOdd;
	}
}