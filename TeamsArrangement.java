
class TeamsArrangement {

	public static void main(String[] args){
		System.out.println(NoOfTeams(5,5));
	}

	public static int NoOfTeams(int N , int M){
		int teams = (N + M) / 4;

		if(teams <= N && teams <= M){
			return teams;
		}
		return Math.min(N,M);
	}
}