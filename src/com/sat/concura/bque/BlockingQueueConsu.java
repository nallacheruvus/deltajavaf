package com.sat.concura.bque;

import java.util.concurrent.BlockingQueue;

import com.sat.dbut.BooksUtilsCls;
import com.sat.recs.Books;

public class BlockingQueueConsu implements Runnable {
	BooksUtilsCls cls=new BooksUtilsCls();
	protected BlockingQueue<Books> bbQueue;
	public BlockingQueueConsu(BlockingQueue<Books> bb){
		this.bbQueue=bb;
		
	}
	@Override
	public void run() {
		var s=cls.retBooks().size();
		for (int i = 0; i < s; i++) {
			try {
				System.out.println(bbQueue.take().toString());
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}
