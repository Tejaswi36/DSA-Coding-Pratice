class NFarmers {
	
	public static void main(String[] args){
		System.out.println(totalLand(3));
	}

	public static int totalLand(int n){
		int previous = 0;
		int sum = 0;
			
		for(int i = 1 ; i <= n ;i++){
			int current = previous ^ i;
			sum += current;
			previous = current;		
		}
		return sum;
	}
}