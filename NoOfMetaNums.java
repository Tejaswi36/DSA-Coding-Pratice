
class NoOfMetaNums {
	
	public static void main(String[] args){
		System.out.println(noOfMeta(13));
	}

	public static int noOfMeta(int N){
		int count = 0;
		for(int i = 1 ; i <= N ; i++){
			if(metaNum(i)){
				count++;
			}
		}
		return count;
	}
	public static boolean metaNum(int n){
		if(n % 10 == 0){
			return false;
		}else if(n % 8 == 0){
			return true;
		}
		return false;
	}
}