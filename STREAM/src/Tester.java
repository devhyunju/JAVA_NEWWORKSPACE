import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Tester {

	public static void main(String[] args) {
		Predicate<Integer> p = x -> x >0;
		System.out.println(p.test(5));
	
		Function<String, Integer> f = s -> s.length(); 
		System.out.println(f.apply("Hello"));
		
		Consumer<String> printer = s -> System.out.println(s);
		printer.accept("Hello World");
	
		Supplier<Double> randomValue = () -> Math.random(); 
		System.out.println(randomValue.get());
	
	}
}
