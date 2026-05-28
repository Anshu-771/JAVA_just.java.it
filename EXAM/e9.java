class Counter{
    private int count;

    public Counter(){
        count=0;
    }

    public synchronized void Increment(){
        count++;
    }
    public int getcount(){
        return count;
    }
}


class MyThread extends Thread{
    private Counter c;
    public MyThread(Counter c){
        this.c = c;
    }
    @Override
    public void run(){
        for(int i = 0;i<10000;i++){
            c.Increment();
        }
    }
}


public class e9 {
    public static void main(String[] args) {
        Counter c = new Counter();
        MyThread t1 = new MyThread(c);
        MyThread t2 = new MyThread(c);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            // TODO: handle exception
        }

        System.out.println(c.getcount());
        System.out.println("done");
    }
}
