class ThreadDemo1 extends Thread{

    @Override
    public void run() {
        for(int i=0;i<10;i++)
        {
            System.out.println("child thread"+i);
        }
    }    
}

 class tree{
    public static void main(String[] args) {
        
    
    ThreadDemo1 t=new ThreadDemo1();
    t.start();
    for(int i=0;i<10;i++)
        {
            System.out.println("main thread"+i);
        }
}
}