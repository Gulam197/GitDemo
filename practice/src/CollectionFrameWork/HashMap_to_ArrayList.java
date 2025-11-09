package CollectionFrameWork;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMap_to_ArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> map = new HashMap<>();
		
		map.put("Amazon", 530000);
		map.put("Flipkart",430000);
		map.put("Walmart",130000);
	    map.put("Cisco", 230000);
	    
//	    CONVERT HASHMAP KEYS TO ARRAYLIST
	    
	   List<String> compList = new ArrayList<String>(map.keySet());
	   for(String list:compList)
	   {
		   System.out.println(list);
	   }
	   
//	   CONVERT HASHMAP VALUES TO ARRAYLIST
	   
	   List<Integer> empList = new ArrayList<Integer>(map.values());
	   for(Integer emp:empList)
	   {
		   System.out.println(emp);
	   }
	   
//	   CONVERT HASHMAP KEY--VALUE PAIRS TO ARRAYLIST
	   System.out.println("using kay-value pair");
	   ArrayList<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());
	   System.out.println("Entries: " + entryList);
	   
	   

	}

}
