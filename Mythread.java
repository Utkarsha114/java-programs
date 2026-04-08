package p2;

public class Mythread implements Runnable{
	
	public void run() {
		System.out.println("Thread is running");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mythread t= new Mythread();
		Thread t1= new Thread(t);
		// not multithreading same thread run
		//t.run();    //in-built method in thread clss. used to run the thread. no new thread is created.
		
		//start parallel runs
		t1.start();   //in-built method in thread clss. used to start the thread means create a new thread.
		// inside start, run is executed.
		// e.g.: chrome has many tabs. tabs are thread and chrome is start.
	}

}




