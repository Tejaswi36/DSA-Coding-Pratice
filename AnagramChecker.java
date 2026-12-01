import java.util.*;

class AnagramChecker {

	public static void main(String[] args){
				
		String str1 = "Listen";
		String str2 = "Silent";
		System.out.println( checking(str1 , str2));
	}

	public static Boolean checking(String str1 , String str2){

		str1 = str1.toLowerCase();
		str2 = str2.toLowerCase();
	
		char[] arr1 = str1.toCharArray();
		char[] arr2 = str2.toCharArray();

		Arrays.sort(arr1);
		Arrays.sort(arr2);

		return Arrays.equals(arr1,arr2);
		
	}
}