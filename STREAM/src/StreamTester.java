import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamTester {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("a", "b", "c"));
		Stream<String> stream1 = list.stream();
		
		String[] array = {"a", "b", "c"};
		Stream<String> stream2 = Arrays.stream(array);
		Stream<String> stream3 = Stream.of("a","b", "c");
		
		IntStream inStream = IntStream.range(1,5);
		IntStream inStream2 = IntStream.rangeClosed(1,5);
	
		public static void main(String[] args) {
			List<Integer> list = Arrays.asList(-1, 0, -7, 1, 2, 3, -3, 4, 5,6);
			List<Integer> list2 = list.stream()
										.filter(x -> x >0)
										.map(x -> x*2)
										.collect(Collectors.toList());
		System.out.println();	
		}
		
		void process(Collection c, Predicate p, Function f) {
			
		}
	}

}
