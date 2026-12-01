
class ReplaceCharacter {

	public static void main(String[] args){
		System.out.println(replacing("apples",'a','p'));
	}

	public static String replacing (String str , char ch1 , char ch2){
		
		StringBuilder result = new StringBuilder();
		for(int i = 0 ; i < str.length() ; i++){
			if(str.charAt(i) == ch1){
				result.append(ch2);
			}else if(str.charAt(i) == ch2){
				result.append(ch1);
			}else{
				result.append(str.charAt(i));
			}
		}

		return result.toString();
	}
}