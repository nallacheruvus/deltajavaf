package com.sat.concura.bque;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BQueueTester {

	public static void main(String[] args) {
		BlockingQueue<String> bQueue=new ArrayBlockingQueue<String>(3);
		BlockingQueueProducer prod=new BlockingQueueProducer(bQueue);
		BlockingQueueConsumer cons=new BlockingQueueConsumer(bQueue);
		(new Thread(prod)).start();
		(new Thread(cons)).start();
	}

}
