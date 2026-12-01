
class FloorDigit {

	public static void main(String[] args){
		System.out.println(performing(25));
	}

	public static int performing(int N){
		if(N > 9){
			if(N % 2 == 0){
				return (int)Math.floor((N-2)/2);
			}else{
				return (int)Math.floor(N/2);
			}
		}else{
			return N;
		}

	}
}