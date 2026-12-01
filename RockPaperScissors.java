		
class RockPaperScissors {

	public static void main(String[] args){
		System.out.println(finding("Rock"));
	}

	public static String finding(String A){
		A = A.toLowerCase();
		if( A.equals("rock")){
			return "paper";
		}else if( A.equals("paper")){
			return "Scissors";
		}else if (A.equals("scissors")){
			return "Rock";
		}else{
			return "Invalid Input";
		}
	}
}