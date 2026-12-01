import java.util.*;
class ProductSmallestPair{
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int[] arr = new int[n];
		for(int i = 0 ; i < n ; i++){
			arr[i] = sc.nextInt();
		}
		
		int sum = sc.nextInt();
		
		System.out.println(leastProduct(n,arr,sum));

	}

	static int leastProduct(int n ,int[] arr , int sum){
		int least = Integer.MAX_VALUE;
		int secLeast = Integer.MAX_VALUE;

		for(int i = 0 ; i < n ; i++){
			if(arr[i] < least){
				secLeast = least;
				least = arr[i];
			}else if(arr[i] < secLeast && arr[i] != least){
				secLeast = arr[i];
			}
		}
		
		int prod = least * secLeast;
		if(prod <= sum){
			return prod;
		}

		return -1;	
				
	}
}