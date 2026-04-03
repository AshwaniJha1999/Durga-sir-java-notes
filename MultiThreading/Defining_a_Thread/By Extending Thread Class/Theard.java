class myThread extends Thread{
	public void run(){
		for(int i=0;i<5;i++){
			System.out.println(" child thread :");
		}
	}
}
class test{
	public static void main(String[] args){
		myThread t=new myThread();
		t.start();
		for(int i=0;i<5;i++){
			System.out.println(" parent thread :");
		}
	}
}