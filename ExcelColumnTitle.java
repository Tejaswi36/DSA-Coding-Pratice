import java.util.*;
class ExcelColumnTitle{
	public static void main(String[] args){
		System.out.println(base26(701));
	}

	public static String base26(int columnNum){
		StringBuilder result = new StringBuilder();
		while(columnNum > 0){
			columnNum--;
			int remainder = columnNum % 26;
			result.append((char)('A'+remainder));
			columnNum /= 26;
		}
		return result.reverse().toString();
	}
}