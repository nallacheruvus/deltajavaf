package com.sat.concura.bque;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.BlockingQueue;

public class BlockingQueueProducer implements Runnable {
	protected BlockingQueue<String> bQueue;
	
	public BlockingQueueProducer(BlockingQueue<String> b) {
		this.bQueue=b;
	}
	
	@Override
	public void run() {
		try {
			Thread.sleep(3000);
			bQueue.put("Ahura Mazda");
			Thread.sleep(2000);
			bQueue.put("Zorastrianism");
			Thread.sleep(1000);
			bQueue.put("Taoism and Shintoism");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
