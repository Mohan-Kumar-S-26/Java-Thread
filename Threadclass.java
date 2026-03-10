
import java.util.*;

class Worker implements Runnable{
    int id;
    int days;

    public Worker(int id,int days){
        this.id  = id;
        this.days = days;
    }
    public void run(){
        for(int i = 1;i<=days;i++){
            System.out.println("Machine "+id+" working on day"+i);
        }
    }
}

class Main4{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        for(int i = 0;i<n;i++){
            Worker worker= new Worker(i,n);
            Thread thread = new Thread(worker);
            thread.start();
        }
    }
}