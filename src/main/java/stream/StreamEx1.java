package stream;
import java.util.ArrayList;
//스트림 3교시
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamEx1 {

	public static void main(String[] args) {
		List<String> list1 = new ArrayList<String>();
		list1.add("홍길동"); list1.add("김하나"); list1.add("김자바"); //여기 두줄이랑
		
		List<String> list = Arrays.asList("홍길동", "김하나", "김자바"); //여기랑 같음
//		for(String name : list) { //이것도 쓸 수 있지만
//			System.out.println(name);
//		}
		
//		Stream<String> stream = list.stream(); 이것도 쓸 수 있지만
		list.stream().forEach(n -> System.out.println(n)); //람다식으로 
	}

}
