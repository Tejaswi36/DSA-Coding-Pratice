class LastWordLength {
	public static void main(String[] args){
		String str = "luffy is still joyboy";
		System.out.println(lastWordLngth(str));
	}

	public static int lastWordLngth (String str){
		String[] words = str.trim().split("\\s+");
		String lastWord = words[words.length - 1];
		return lastWord.length();
	}
}