package MultiThreading;

public class Program1 {

    static class test extends Thread {

        public void run() {
            System.out.println("thread tesk");
        }

        public static void main(String[] args) {
            test t1 = new test();
            t1.start();
        }
    }

}
