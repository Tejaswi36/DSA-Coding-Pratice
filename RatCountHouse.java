class RatCountHouse{
	public static void main(String[] args){
		int r = 7;
		int unit = 2;
		int n = 8;
		int[] arr = {2,8,3,5,7,4,1,2};
		
		System.out.println(suffientFood(r,unit,n,arr));
		
	}

	public static int suffientFood(int r, int unit, int n,int[] arr){
		int req = r * unit;
		int food = 0;
		
		for(int i = 0 ; i < n ; i++){
			food += arr[i];
			
			if(food >= req){
				return i+1;
			}
		}
		return -1;
	}
}