
public class _forif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for (int i = 1; i <= 10; i++) {   // 초 / 조 / 증 이 모두 있는 일반적인 for문
            if (i == 5) {                 // i가 5가 되면
                System.out.println("i가 5라서 반복을 종료합니다.");
                break;                    // 반복문 즉시 종료
            }

            System.out.println("i = " + i);
        }

        System.out.println("프로그램 종료");
	}

}
