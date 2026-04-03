class MyThread1 extends Thread
{
	public void run()
	{
		System.out.println("run method present in thread class");
	}
	public void run(int i)
	{
		System.out.println("normal run method ");
	}
}
class OverloadingThread
{
	public static void main(String[] args)
	{
		MyThread1 t=new MyThread1();// new thread creation
		t.start(); // Staring of new thread job 
		
		System.out.println("main thread");//main thread job
		//t.run(10);// main thread job
	}
}