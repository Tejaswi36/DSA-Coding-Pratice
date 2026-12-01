import java.util.*;

public class Dec2NBase {

	public static void main(String[] args){

		System.out.println(converting(12,718));
		
		System.out.println(advConverting(21,5678));
	}

	public static String converting(int n , int num){

		String result = "";
		ArrayList<Integer> temp = new ArrayList<>();
	
		while(num != 0){
			temp.add(num % n);
			num = num / n;
		}

		for(int i = 0 ; i < temp.size(); i++){
			if(temp.get(i) > 9){
				result = (char) (temp.get(i) + 55) + result;
			}else{
				result = temp.get(i) + result;
			}
		}

		return result;
	}

	public static String advConverting(int n , int num){
		
		String result = "";
		while(num != 0){
			int rem = num % n;
			if(rem > 9){
				result = (char)(rem - 9 + 64) + result;
			}else{
				result = rem + result;
			}

			num = num / n;
		}

		return result;
	}
}