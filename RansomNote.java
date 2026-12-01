class RansomNote {
	public static void main(String[] args){
		System.out.println(canConstruct("aabb","ababc"));
	}

	public static boolean canConstruct(String ransomNote, String magazine){
		int[] count = new int[26];

		for(char ch : magazine.toCharArray()){
			count[ch - 'a']++;
		}

		for(char ch : ransomNote.toCharArray()){
			count[ch - 'a']--;

			if(count[ch - 'a'] < 0){
				return false;
			}
		}
		return true;
	}
}