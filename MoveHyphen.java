
public class MoveHyphen{

	public static void main(String[] args){
		String str = "Move-Hyphens-to-Front";
		int n = str.length();
		System.out.println(movingHyphens(str,n));

		System.out.println(movingHyphen2(str,n));
	}

	public static String movingHyphens(String str, int n){
		
		String result = "";
		
		int count = 0;
		for (int i = 0 ; i < n ; i++){
			if(str.charAt(i) == '-'){
				count++;
			}
		}
		while(count != 0){
			result += '-';
			count--;
		}
		
		for(int i = 0 ; i <n ; i++){
			if(str.charAt(i) != '-'){
				result += str.charAt(i);
			}
		}

		return result;
	}

	public static String movingHyphen2(String str, int n){
		String result = "";

		for(int i = 0 ; i < n ; i++){
			if(str.charAt(i) == '-'){
				result = str.charAt(i) + result;
			}else{
				result += str.charAt(i);
			}
		}

		return result;
	}
}