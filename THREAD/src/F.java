import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class F {
	void f() throws InterruptedException, ExecutionException {
		ExecutorService executor = Executors.newFixedThreadPool(3);
		Future<Integer> future = executor.submit(()-> {
			Thread.sleep(1000);
			return 100 + 200; 

		});
		System.out.println("계산 중...");
		Integer result = future.get(); 
		System.out.println("결과" + result);//300
		executor.shutdown();
		
	}
}
