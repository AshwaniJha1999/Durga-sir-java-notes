public class Ashu extends Thread{
    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName() + " is running ");
        }
    }
}
class prac{
    public static void main(String[] args) {
        for(int i=1;i<5;i++){
            Ashu t=new Ashu();
            t.setName("thread "+i);
            t.start();
        }

        System.out.println("i am main thread");

    }
}


