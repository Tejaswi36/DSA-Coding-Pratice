
class StringConvertion{
	
	public static void main(String[] args){
		System.out.println(convertions("AbcdEfG"));
	}

	public static String convertions(String str){

		int lowerCount = 0;
		int upperCount = 0;
		for(int i = 0 ; i < str.length(); i++){
			char ch = str.charAt(i);

			if(ch >= 'a' && ch >= 'z'){
				lowerCount++;
			}else{
				upperCount++;
			}
		}

		if(lowerCount > upperCount){
			return str.toLowerCase();
		}else{
			return str.toUpperCase();
		}
	}
}