class Test{
	int i=10;
	{
		m1();
	System.out.println("first instance block");
    }
	Test(){
		System.out.println("constructor");
	}
	public static void main(String[] args){
		Test t=new Test();
		System.out.println("Main");
		Test t1=new Test();
	}
	public void m1(){
		System.out.println(j);
	}
	{
		System.out.println("Second instance block");
	}
	int j=20;
}