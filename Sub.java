//method overriding
class Sup {
    void abc() {
        System.out.println("parent");
    }
}
class Sub extends Sup {

    void abc() {
        System.out.println("child");
    }
    public static void main(String[] args) 
	{
        Sub s = new Sub();
        s.abc();
    }
}