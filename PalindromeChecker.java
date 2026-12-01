class PalindromeChecker{
	public static void main(String[] args){
		String str = "race a car";
		System.out.println(isPalindrome(str));
	}

	public static boolean isPalindrome(String str){
		String rev = "";
		str = str.replaceAll("[^a-zA-Z]","").toLowerCase();
		for(int i = str.length() - 1 ; i >= 0 ; i--){
			rev += str.charAt(i);
		}

		return str.equals(rev);
	}
}