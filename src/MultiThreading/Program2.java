package MultiThreading;

class Test implements Runnable
{
    public void run() {
        System.out.println("thread task 2");
    }

    public static void main(String[] args) {
        Test t = new Test();             // Step 1: Create an object of the class implementing Runnable
        Thread th = new Thread(t);       // Step 2: Pass the Runnable object to the Thread constructor
        th.start();                      // Step 3: Start the thread (calls run() method)
    }
}
