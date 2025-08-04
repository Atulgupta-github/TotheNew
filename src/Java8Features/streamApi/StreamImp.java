package Java8Features.streamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamImp {

	public static void main(String[] args) {
		Integer arr[] = {2,4,5,5,54,54,44,233,6,7,8,87,54,54,3,43,54,5423,233,4,5,6,65,656,3,23,45,76,8787,7785};
	
		List<Integer> iList =Arrays.asList(arr);
		System.out.println(iList);
		
		List<String> sList=iList.stream().filter(e->e<50).map(e->e.toString()).collect(Collectors.toList());
		System.out.println(sList);
		long count = iList.stream().filter(e->e<50).count();
		System.out.println(count);
		int max = iList.stream().mapToInt(e->e).max().getAsInt();
		System.out.println(max);
		int secMx = iList.stream().mapToInt(e->e).filter(e->e<max).max().getAsInt(); 
		System.out.println(secMx);
		System.out.println(iList.stream().sorted().collect(Collectors.toList()));
		List<Integer>sortList=iList.stream().sorted().collect(Collectors.toList());
		/*sortList.forEach(e->{
			System.out.println(e*5);
		});*/
		Set<Integer> set = iList.stream().collect(Collectors.toSet());
		
		Map<Integer,Integer> map =set.stream().collect(Collectors.toMap(Integer :: valueOf, Integer:: valueOf));
		System.out.println(map);
		List<Integer> keySeT= map.keySet().stream().collect(Collectors.toList());
		System.out.println(keySeT);
		
		List<Integer> valuSET= map.values().stream().collect(Collectors.toList());
		System.out.println(valuSET);
		
		Map<Integer,Integer> fmap = map.entrySet().stream().filter(e->e.getKey()>100).collect(Collectors.toMap(e->e.getKey(), e->e.getValue())); 
		System.out.println(fmap);
	
		
		Map<Integer,Integer> frqMap= new HashMap<Integer, Integer>();
		
		iList.forEach(e->{
			frqMap.put(e, frqMap.getOrDefault(e, 0)+1);
		});
		System.out.println(frqMap);
		
		
		Map<Integer,Integer> frq1Map= frqMap.entrySet().stream().filter(e->e.getValue()>1).collect(Collectors.toMap(e->e.getKey(), e->e.getValue()));
		System.out.println(frq1Map);
		
		Map<Integer,Integer> f21map = iList.stream().collect(Collectors.groupingBy(e->e,Collectors.summingInt(e->1)));
	}
	

}
