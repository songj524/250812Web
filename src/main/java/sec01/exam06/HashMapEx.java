package sec01.exam06;
//595
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapEx {

	public static void main(String[] args) {
		//Map 컬렉션 생성
//		Map<String, Integer> map = new HashMap<String, Integer>();
		Map<String, Integer> map = new Hashtable<String, Integer>();
		
		//객체저장
		map.put("신용권", 85);
		map.put("홍길동", 90);
		map.put("동장균", 80);
		map.put("홍길동", 95);
		System.out.println("총 Entry 수: " + map.size());
		
		//객체 찾기
		System.out.println("\t홍길동 : " + map.get("홍길동"));
		System.out.println();
		
		System.out.println("************");
		for(String name : map.keySet()) {
			System.out.println(map.get(name));
		}
		System.out.println("************");
		
		Set<String> keySet = map.keySet();
		Iterator<String> keyIterator = keySet.iterator();
		while(keyIterator.hasNext()) {
			String key = keyIterator.next();
			Integer value = map.get(key);
			System.out.println("\t" + key + " : " + value);
		}
		System.out.println();
		
		map.remove("홍길동");
		System.out.println("총 Entry 수: " + map.size());
		
		Set<Map.Entry<String, Integer>> entrySet = map.entrySet();
		Iterator<Map.Entry<String, Integer>> entIterator = entrySet.iterator();
		
		while(entIterator.hasNext()) {
			Map.Entry<String, Integer> entry = entIterator.next();
			String key = entry.getKey();
			Integer value = entry.getValue();
			System.out.println("\t" + key + " : " + value);
		}
		System.out.println();
		
		map.clear();
		System.out.println("총 Entry 수: " + map.size());
	}

}
