
class FindSuperior{

	public static void main(String[] args){
		int[] arr = {8,10,6,2,9,7};
		superiorElement(arr,arr.length-1);
	}

	public static void superiorElement(int[] arr , int n){
		for(int i = 0 ; i < n ; i++){
			boolean superior = true;
			for(int j = i+1 ;j < n ; j++){
				if(arr[j] >= arr[i]){
					superior = false;
					break;
				}
			}

			if(superior){
				System.out.println(i);
			}
		}
				 
	}
}

