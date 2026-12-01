import java.util.Scanner;

public class FindTerm{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter senetene: ");
        String S = sc.nextLine();
        System.out.println("Enter the word: ");
        String T = sc.nextLine();

        System.out.println(hasSubString(S, T));
        
    }

    public static boolean hasSubString(String S,String T){
        String[] words = S.trim().split("\\s+");
        for(int i = 0; i < words.length; i++){
            if(T.equals(words[i])){
                return true;
            }
        }
        return false;
    }
}