package dd;

public class _test_arr2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

		int arr2[];
		arr2 = new int[arr.length];
		int k = 0;
		
		for (int i = arr.length ; true ; i--) {
			arr2[k] = arr[i];
			System.out.println(arr2[k]);
			
			k++;
			
			if (i == 0) {
				break;
				
			}
		}

	}
}
