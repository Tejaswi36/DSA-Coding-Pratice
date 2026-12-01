import java.util.*;

class DiffNum{
	
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int[] arr = new int[n];
		for(int i = 0 ; i < n ; i++){
			arr[i] = sc.nextInt();
		}

		int num = sc.nextInt();

		int diff = sc.nextInt();

		System.out.println(findCount(n,arr,diff,num));
	}

	static int findCount(int n ,int[] arr , int diff , int num){
		int count = 0;
		
		for (int i = 0 ; i < n ; i++){
			if(Math.abs(arr[i] - num) <= diff){
				count++;
			} 
		}
		
		return count;
		
	}	

}