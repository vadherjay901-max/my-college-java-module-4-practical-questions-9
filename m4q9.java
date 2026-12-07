
class MyThread extends Thread {
    public void run() {
        System.out.println(
            Thread.currentThread().getName() +
            " Priority: " +
            Thread.currentThread().getPriority()
        );

        for (int i = 1; i <= 5; i++) {
            System.out.println(
                Thread.currentThread().getName() +
                " : " + i
            );
        }
    }
}

public class m4q9 {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t1.setName("Low Priority");
        t2.setName("Normal Priority");
        t3.setName("High Priority");

        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);

        t1.start();
        t2.start();
        t3.start();
    }
}
