
public class Page {
	int page = 2; 
	int pageSize = 3;
	
	List<Integer> paged = numbers.stream()
			.skip(page-1)*(pageSize)
			.limit(pageSize)
			.collect(Collectors.toList());
}
