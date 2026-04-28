package dd;

public class _01_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[] = {1,2,3,4,5,6,7,8,9,10};
		
		// 배열입력 코드
		/*
		arr = new int[10];
		
		for (int i = 0; i < 10; i++) {
			arr[i] = i + 1;
		}
		*/
		
		int arr2[];
		arr2 = new int[arr.length];
		
		for (int i = 0 ; i < arr.length ; i++) {
			arr2[i] = arr[i];
			System.out.println(arr2[i]);
		}
	}

}
