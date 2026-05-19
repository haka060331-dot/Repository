// RandomTimerクラスを書く
// mainメソッドを含むQuickPressクラスを書く
import java.util.Random ;
import java.util.Scanner;
class RandomTimer extends Thread{
    //フィールド
    long count;
    boolean running = true;
    Random r = new Random();

    RandomTimer(int maxWait) {
        if(maxWait % 10 != 0){
            //maxWaitを10の倍数い補正
            maxWait = (maxWait / 10) * 10;
        }
        count = (long)(r.nextDouble()*(maxWait/10))*10;
    }
    @Override public void run() {
        while (running) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
            System.out.println(e);
            }
            count -= 10;
            if (count==0) {
                //一度だけ
                System.out.println("*");
            }
        }
    }
    public long responseTime() {
        //秒数を返す
        return -count;
    }
    public void stopRunning() {
        //runの停止
        running = false;
    }
}

public class QuickPress {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        RandomTimer t = new RandomTimer(6000);
        System.out.print("Hit Enter to start:");
        stdIn.nextLine();
        //enterを押したら開始

        t.start();
        System.out.print("Hit Enter:");
        stdIn.nextLine();
        System.out.println(t.responseTime() + " ms");
        t.stopRunning();
        //runの停止
        try {
            t.join();
        } catch (InterruptedException e) {
        e.printStackTrace();
        }
    }
}
//課題により追加