//using yield,sleep,interrupt methods
class A extends Thread {
    public void run() {
        for (int i = 1; i <= 100; i++) {
            System.out.println("Thread A : " + i);

            if (i == 15) {
                System.out.println("A is yielding...");
                Thread.yield();
            }
        }
        System.out.println("A Completed");
    }
}

class B extends Thread {
    public void run() {
        try {
            for (int i = 1; i <= 100; i++) {
                System.out.println("Thread B : " + i);

                if (i == 70) {
                    System.out.println("B is sleeping for 5 seconds...");
                    Thread.sleep(5000);
                }
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("B Completed");
    }
}

class D extends Thread {
    public void run() {
        for (int i = 1; i <= 100; i++) 
		{
            if (Thread.currentThread().isInterrupted())
			{
                System.out.println("Thread D Interrupted");
                break;
            }
            System.out.println("Thread D : " + i);
            if (i == 80) {
                interrupt();
            }
        }
    }

    public static void main(String[] args) {

        A t1 = new A();
        B t2 = new B();
        D t3 = new D();

        t1.start();
        t2.start();
        t3.start();
    }
}