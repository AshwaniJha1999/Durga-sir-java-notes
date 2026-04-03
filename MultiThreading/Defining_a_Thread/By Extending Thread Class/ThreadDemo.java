class m extends Thread{
	public void run()
	{
		for(int i=0;i<10;i++)
		{
		System.out.println("child thread "+i);
	    }
	}
}
class ThreadDemo{
	public static void main(String[] args)
	{
		m t=new m();
		t.start();
		for(int i=0;i<10;i++)
		{
			System.out.println("m thread "+i);
		}
	}
}