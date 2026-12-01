
class ExcelColumnNumber{
	public static void main(String[] args){
		System.out.println(findColNum("ABC"));
	}

	public static int findColNum(String columnTitle){
		int result = 0;
		for(int i = 0 ; i < columnTitle.length() ; i++){
			int value = columnTitle.charAt(i) - 'A' + 1;
			result = result * 26 + value;
		}
		return result;
	}
}