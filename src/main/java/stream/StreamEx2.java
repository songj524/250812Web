package stream;
import java.util.ArrayList;
//스트림 3교시
import java.util.Arrays;
import java.util.List;

class Student{
	private String name;
	private int score;
	
	public Student(String name, int score) {
		this.name = name;
		this.score = score;
	}

	public String getName() {
		return name;
	}

	public int getScore() {
		return score;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + "]";
	}
	
	
}

public class StreamEx2 {

	public static void main(String[] args) {
		List<Student> list1 = new ArrayList<>();
		list1.add(new Student("홍길동", 98));
		list1.add(new Student("김하나", 76)); 
		list1.add(new Student("김자바", 69)); 
		
		List<Student> list = Arrays.asList(new Student("홍길동",98), new Student("김하나", 76), new Student("김자바",69)); //여기랑 같음
//		for(Student stu : list) { 
//			System.out.println(stu);
//		}
		
//		Stream<String> stream = list.stream(); 이것도 쓸 수 있지만
		list.stream().forEach(n -> System.out.println(n)); //람다식으로 
		double avg = list.stream().mapToInt(Student :: getScore).average().getAsDouble();
		System.out.println(avg);
	}

}
