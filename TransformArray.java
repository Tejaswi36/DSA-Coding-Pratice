
public class TransformArray {
	
	public static void main(String[] args){
		int[] arr = {0,11,33,7,0};
		System.out.println(transforming(arr,arr.length));
	}

	public static int transforming(int[] arr , int n){

		int sum = 0;
		for(int i = 0 ; i < n ; i++){
			int ops = arr[i] - ((i % 7) * 3);
			if(arr[i] % 11 == 0){
				ops += arr[i] / 11;
			}
			sum += ops;
		}
		
		return sum;
	}
}