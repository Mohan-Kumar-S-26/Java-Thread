import java.util.*;
class Machine extends Thread{
    int id;
    int days;

    public Machine(int id,int days){
        this.id  = id;
        this.days = days;
    }
    public void run(){
        for(int i = 1;i<=days;i++){
            System.out.println("Machine "+id+" working on day"+i);
        }
    }
}
class Main3{
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        for(int i = 0;i<n;i++){
            Machine machine = new Machine(i,n);
            machine.start();
        }
    }
}