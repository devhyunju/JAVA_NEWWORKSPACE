package inter;

import java.util.ArrayList;
import java.util.Arrays;

public class A {
	//베열 정렬 
	void a5() {
		int[] arr = {5, 4,  3, 2, 1};
	
		for(int a = 0; a < arr.length -1 ; a++) {
			for(int i = 0; i < arr.length -1 ; i++) {
			int temp = 0; 
			if(arr[i] > arr[i+1]);{
			temp = arr[i+1];
			arr[i+1] = arr[i];
			arr[i] = temp; 
			}
		}
	}
		System.out.println(Arrays.toString(arr));
	}
	
	
	//2차원 배열 연습 
	void a4() {
		int[][] arr = new int[][] {
								{7, 8}
								,{9,10}
								,{10,11,12}
								};
		for(int a = 0; a < arr.length ; a++){
			for(int b = 0 ; b  <arr[a].length ; b++ ) {
				System.out.println(arr[a][b]);
			}
		}
	}
	
	//1부터 10까지의 수 중 짝수만 배열에 저장하시오. 
	int a4[] = new int[5];
	
	int idx = 0; 
	void a3() {
		for(int i = 1 ; i < 11; i++) {
		if (0 == i % 2) {
				a4[idx] = i ;
				idx++; 
		}
		}
		System.out.println(Arrays.toString(a4));
	}
	
	//배열 선언 3가지 방법 
	int a[] = {1, 2, 3};
	int a2[] = new int[] {1,2,3};
	int a3[] = new int[3];
	
	//배열 출력하기 
	void a2() {
		for(int i = 0 ; i <= a.length ; i++) {
			System.out.println(a[i]);
		}
	}
	
	//구구단 출력하기 
	void a() {
		for(int i = 2; i <= 9; i++) {
			for(int j = 1; j <=9 ; j++)
				System.out.printf("%d * %d = %d \n", i , j, i*j);
		}
		}
}
