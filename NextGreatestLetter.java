import java.util.*;
class NextGreatestLetter{
	public static void main(String[] args){
		char letters[] = {'c', 'f', 'j'};
		Scanner sc = new Scanner(System.in);	
		char target = sc.next().charAt(0);
		System.out.println(findCeilingChar(letters,target));
	}

	public static char findCeilingChar(char[] letters, char target){
		int left = 0;
		int right = letters.length - 1;
				
		if((target == 'z') || (target >= letters[right])) return letters[0];		
		
		while(left <= right){
			int mid = left + (right - left) / 2;
			if(letters[mid] <= target){
				left = mid + 1;
			}else if(letters[mid] > target){
				right = mid - 1;
			}
		}
		return letters[left];
	}
}