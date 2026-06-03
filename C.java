//basic threads
class A extends Thread {
    public void run() 
	{
        for (int i = 1; i <= 100; i++) {
            System.out.println("Thread A : " + i);
        }
		System.out.println("A");
    }
}

class B extends Thread {
    public void run() 
	{
        for (int i = 1; i <= 100; i++) {
            System.out.println("Thread B : " + i);
        }
		System.out.println("B");
    }
}

class C extends Thread {
    public void run() 
	{
        for (int i = 1; i <= 100; i++) {
            System.out.println("Thread C : " + i);
        }
		System.out.println("C");
    }
    public static void main(String[] args) {

        A t1 = new A();
        B t2 = new B();
        C t3 = new C();

        t1.start();
        t2.start();
        t3.start();
    }
}