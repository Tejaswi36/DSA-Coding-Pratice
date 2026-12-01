import java.util.*;
class DifferenceOfSums{

	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int m = sc.nextInt();

		System.out.println(differences(n,m));
	}
	
	static int differences(int n , int m){
		int divisibleSum = 0;
		int nonDivisibleSum = 0;
		
		for(int i = 1 ; i <= m ; i++){
			if( i % n == 0){
				divisibleSum += i;
			}else{
				nonDivisibleSum += i;
			}
		}

		int result = Math.abs(divisibleSum - nonDivisibleSum);
		
		return result;
	}
	
}