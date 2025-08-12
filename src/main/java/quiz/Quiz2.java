package quiz;
//다음 코드의 출력결과는?
import java.util.Arrays;
import java.util.List;

public class Quiz2 {

	public static void main(String[] args) {
		List<String> words= Arrays.asList("Java", "Lambda","Stream");
		words.stream()
		.map(word -> word.toUpperCase())
		.forEach(System.out::println);
	}

}
