package dd;

public class test_03 {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        // 버블정렬 (내림차순: 큰 숫자가 앞으로)
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {    // 내림차순, 오름차순이면 > 로 바꾸기
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // 결과 출력
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

