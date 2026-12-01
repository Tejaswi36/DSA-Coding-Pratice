class Power{
	public static void main(String[] args){
		System.out.println(myPow(2.0000,-2));
	}

	public static double myPow(double x, int n) {
        	double pow = 1;
		long expo = n;
		if(expo < 0){
			expo = -expo;
			x = 1/x; 
		}
        	for(int i = 1; i <= expo ;i++){
                	pow *= x;
        	}
		return pow;
    	}
}