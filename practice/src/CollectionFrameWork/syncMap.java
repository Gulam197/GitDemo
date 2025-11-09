package CollectionFrameWork;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class syncMap {

	public static void main(String[] args) {
		
		// to synchronize the hashMap
		
		Map<String,String> map1 = new HashMap<String,String>();
		map1.put("1","Naveen" );
		map1.put("2","Tom" );
		map1.put("3","Lisa" );
		Map<String,String> synhMap=Collections.synchronizedMap(map1);
		System.out.println(synhMap);
		
		//concurrentHashmap
		
		ConcurrentHashMap<Integer,String> conMap=new ConcurrentHashMap<Integer,String>();
		conMap.put(1,"Java" );
		conMap.put(2,"Python" );
		conMap.put(3,"Rubby" );
		
//		using java8 stream lambda function
		System.out.println("using lambda expression");
		conMap.forEach((k,v)->System.out.println("keys = " + k + " values = " + v));
		
//		using iterators
//		  System.out.println("using iterators");
//		  Iterator it=conMap.entrySet().iterator();
//		  while(it.hasNext()) {
//			  Map.Entry pairs=(Map.Entry)it.next();
//			  System.out.println(pairs.getKey() + " = " + pairs.getValue());
//		  }
//	using iterator	
		Iterator<Entry<Integer, String>> it = conMap.entrySet().iterator();
		while(it.hasNext())
		{
			Entry<Integer, String> entry =  it.next();
			System.out.println(entry.getKey() + "=" + entry.getValue());
		}
		
		
	}

}
