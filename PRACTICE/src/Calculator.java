
public class Calculator {
	public static void main(String[] args) {
		int[] numbers = {1, 2, 3, 4, 5};

		for (int i = 4; i >=0 ; i--) {
			if(numbers[i] >= numbers[i-1]) {
				int temp; 
				temp = numbers[i];
				numbers[i] = numbers[i-1];
				numbers[i-1] = temp; 
				
			} 
		}
		
	}
}