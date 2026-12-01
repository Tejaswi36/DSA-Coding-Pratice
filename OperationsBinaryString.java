class OperationsBinaryString{

	public static void main(String[] args){
		System.out.println(binaryOperations("1C0C1C1A0B1"));
	}

	public static int binaryOperations(String str){
		int prev = str.charAt(0) - '0';
		
		for(int i = 1 ; i < str.length() - 1;i+=2){
			char curr = str.charAt(i);
			int next = str.charAt(i+1) - '0';

			if(curr == 'A'){
				prev = prev & next;
			}else if(curr == 'B'){
				prev = prev | next;
			}else if(curr == 'C'){
				prev = prev ^ next;
			}
		}

		return prev;
	}
}