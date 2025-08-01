package com.sat.concura.bque;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

import com.sat.recs.Books;

public class MnBookQueueTester {
	public static void main(String[] args) {
		BlockingQueue<Books> bb=new ArrayBlockingQueue<Books>(15);
		BlockingQueueProd prod=new BlockingQueueProd(bb);
		BlockingQueueConsu cons=new BlockingQueueConsu(bb);
		Thread thProd=new Thread(prod);
		Thread thCons=new Thread(cons);
		thProd.start();
		thCons.start();
	}
}
