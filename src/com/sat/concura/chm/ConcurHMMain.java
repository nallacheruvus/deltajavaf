package com.sat.concura.chm;

import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurHMMain {

	public static void main(String[] args) {
		ConcurrentHashMap<Integer, String> chm=new ConcurrentHashMap<Integer, String>();
		Integer[] arr1= {11,12,13,14,15};
		String[] arr2= {"Physics","Mathematics","Chemistry","Geology","Sociology"};
		for (int i = 0; i < arr2.length; i++) {
			chm.put(arr1[i], arr2[i]);
		}
//		var itra=chm.entrySet().iterator();
//		while(itra.hasNext()) {
//			chm.put(212, "Archaeology");
//			System.out.println(itra.next());
//		}
		
		chm.entrySet().stream().iterator().forEachRemaining(n->{
			chm.put(212, "Quantum Physics");
			chm.put(213, "Georgian Plains Geology");
			System.out.println(n.getKey()+" "+n.getValue());
		});
		System.out.println(Arrays.deepToString(chm.entrySet().toArray()));
	}

	private static void methA() {
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		hm.put(21, "Physics");
		hm.put(22, "Nuclear Physics");
		var itr=hm.entrySet().iterator();
		while(itr.hasNext()) {
			hm.put(23, "Quantum Electro Dynamics");
			System.out.println(itr.next());
		}
	}
	
	

}
