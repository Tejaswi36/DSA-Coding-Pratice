
class BirthdayCakePieces {
	
	public static void main(String[] args){
		System.out.println(noOfPieces(5));
	}

	public static int noOfPieces(int N){
		if( N == 0){
			return 1;
		}

		return noOfPieces(N-1) + N;
	}
}