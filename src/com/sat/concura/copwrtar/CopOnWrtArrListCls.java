package com.sat.concura.copwrtar;

import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopOnWrtArrListCls extends Thread {
	static CopyOnWriteArrayList<String> coparr=new CopyOnWriteArrayList<String>();
	
	@Override
	public void run() {
		coparr.add("Sunny");
		String[] arr= {"Physics","nuclear physics","geo physics","Curvilinear Coordinates","polar coordinates"};
		Arrays.asList(arr).stream().map(n->n.toUpperCase()).forEach(n->{
			coparr.add(n);
		});
	}
	
	public static void main(String[] args) throws InterruptedException {
		coparr.add("Snowy");
		coparr.add("Chilly");
		coparr.add("dry");
		CopOnWrtArrListCls cls=new CopOnWrtArrListCls();
		cls.start();
		Thread.sleep(3000);
		Iterator itr=coparr.iterator();
		while(itr.hasNext()) {
			String s=(String)itr.next();
			System.out.println(s.toUpperCase());
			Thread.sleep(3000);
		}
		System.out.println(coparr);
	}
}
