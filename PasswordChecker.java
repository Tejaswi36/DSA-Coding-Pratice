class PasswordChecker{
	
	public static void main(String[] args){
		System.out.println(checking("aA1_67",6));
		System.out.println(checking("a987 abC012",11));

	}

	public static int checking(String str , int n){
		if(n < 4)
			return 0;
		if(str.charAt(0) >= '0' && str.charAt(0) <= '9')
			return 0;
		int caps = 0;
		int nums = 0;
		for(int i = 0 ; i < n ; i++){
			char ch = str.charAt(i);
			if(ch >= '0' && ch <= '9'){
				nums ++;
			}
			if(ch >='A' && ch <= 'Z'){
				caps++;
			}
			if(ch == ' ' || ch == '/'){
				return 0;
			}
		}
		if(caps < 1 || nums < 1){
			return 0;
		}

		return 1;
	}

}