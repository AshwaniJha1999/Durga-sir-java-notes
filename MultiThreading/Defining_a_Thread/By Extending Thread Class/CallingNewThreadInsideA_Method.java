class MyThread extends Thread
{
    public void start()
	{
		System.out.println("start method"); 
		
		/*if we override start method than 
		it is just like normal method we are not creating a new thread 
	    not recomanded to override start method       */
		
		//but we can Start thread by call super.Start();
		
		super.start();
	}	
	 public void run()
	 {
		 		System.out.println("run method"); // now its run by thread class
	 }
}
class CallingNewThreadInsideA_Method
{
	public static void main(String[] args)
	{
	m t=new m();
    t.start();//not starting a new thread it is just like a normal method call
    //();	
}}