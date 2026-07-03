package OOPS;
// Example for Runnable Interface
class MyThread implements Runnable{
    @Override
    public void run(){
        for(int i = 1 ; i<=10 ; i++){
            System.out.print(i+" ");         
        }System.out.println();
    }
}

// Example of Threas Class
// class MyThread extends Thread{

// }

public class Threading {
    public static void main(String[] args) throws InterruptedException{
        MyThread obj = new MyThread();
        Thread t1 = new Thread(obj);
        t1.start();
        t1.join();      
        System.out.println("Main thread Executed");  
    }
}
