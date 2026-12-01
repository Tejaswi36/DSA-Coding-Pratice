
class OperationChoices {

	public static void main(String[] args){
	
		System.out.println(advOperations(16,20,2));
	}

	public static int advOperations(int a, int b, int c){
		return switch(c){
			case 1 -> a + b;
			case 2 -> a - b;
			case 3 -> a * b;
			case 4 -> a / b;
			default -> -1;
		};
		
	}
}