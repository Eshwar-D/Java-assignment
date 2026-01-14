package javapackage;

class NewThread implements Runnable{
    Thread t;
    NewThread(String name){
        t = new Thread(this,name);
        System.out.println("child thread"+t.getName());
        t.start();
    }
    public void run(){
        for(int i=5;i<0;i--){
            System.out.println(t.getName()+" "+i);
            try{
                t.sleep(500);
            }
            catch(InterruptedException ex){
                System.out.println("handled exception");
            }
        }
        System.out.println(t.getName()+" is finished");
    }
}
public class lab11 {
    public static void main(String args[]) throws InterruptedException{
        Thread t = Thread.currentThread();
        NewThread t1 = new NewThread("one");
        t.sleep(7500);
        System.out.println("main thread ended");
    }    
}
