

class SharedResources{
    private int data;
    private boolean hasdata = false;

    public synchronized void consume(){
        while(!hasdata){
            try {
                wait();
            } catch (Exception e) {
                System.out.println("WAIT COSTOMER");
            }
        }
        hasdata = false;
        System.out.println("C --> "+data);
        notify();
    }

    public synchronized void produce(int value){
        while(hasdata){
            try {
                wait();
            } catch (Exception e) {
                System.out.println("WAIT PRODUCER");
            }
        }
        data = value;
        hasdata = true;
        System.out.println("P --> "+value);
        notify();
    }
}

class P extends Thread{
    private SharedResources sr;
    public P(SharedResources sr){
        this.sr = sr;
    }
    @Override
    public void run(){
        for(int i = 0 ; i<10 ; i++){
            sr.produce(i);
        }
    }
}

class C extends Thread{
    private SharedResources sr;
    public C(SharedResources sr){
        this.sr = sr;
    }
    @Override
    public void run(){
        for(int i = 0 ; i<10 ; i++){
            sr.consume();
        }
    }
    
}

public class e10 {
    public static void main(String[] args) {
        SharedResources s = new SharedResources();
        P p = new P(s);
        C c = new C(s);
        p.start();
        c.start();
    }
}
