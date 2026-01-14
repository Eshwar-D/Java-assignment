package javapackage;

class MyThread extends Thread{
    MyThread(String name){
        super(name);
        System.out.println("child thread"+getName());
        start();
    }
    public void run(){
        for(int i=5;i>0;i--){
            System.out.println(getName()+" "+i);
            try{
                sleep(500);
            }
            catch(InterruptedException ex){
                System.out.println("handled exception");
            }
        }
        System.out.println(getName()+" is finished");
    }
}
public class lab12 {
    public static void main(String args[]) throws InterruptedException{
        Thread t = Thread.currentThread();
        MyThread t1 = new MyThread("one");
        MyThread t2 = new MyThread("two");
        MyThread t3 = new MyThread("three");
        t1.join();
        t2.join();
        t3.join();
        System.out.println("Main thread ended");
    }    
}
