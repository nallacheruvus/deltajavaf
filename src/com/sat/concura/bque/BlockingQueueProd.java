package com.sat.concura.bque;

import java.util.List;
import java.util.concurrent.BlockingQueue;

import com.sat.dbut.BooksUtilsCls;
import com.sat.recs.Books;

public class BlockingQueueProd implements Runnable {
	BooksUtilsCls cls=new BooksUtilsCls();
	protected BlockingQueue<Books> bbQueue;
	public BlockingQueueProd(BlockingQueue<Books> b) {
		this.bbQueue=b;
	}
	
	@Override
	public void run() {
		List<Books> lb=cls.retBooks();
		lb.stream().forEach(n->{
			try {
				Thread.sleep(3000);
				bbQueue.put(n);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		});
	}
}
