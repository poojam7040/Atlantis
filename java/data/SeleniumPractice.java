package data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;


public class SeleniumPractice {
	
        public static void main(String[] args) {

        List<String> list = new ArrayList();
        
        list.add("Pooja");
        list.add("");
        System.out.println(list);
        System.out.println();
        System.out.println(list.size());
        	
        HashSet<Integer> list2 = new HashSet();
        System.out.println(list2.size());
         
        
        HashMap<String,Integer> list3 = new HashMap();
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++++++++");
       Iterator<String> itr=list.iterator();
       while(itr.hasNext()) {
    	   System.out.println(itr.next());
       }
		}	
	
}
