// Abstract class and abstract method
abstract class Vehicle 
{
    abstract void start();
    void fuelType() {
        System.out.println("Vehicle uses fuel or electricity.");
    }
}
class Car extends Vehicle 
{
    void start() {
        System.out.println("Car starts with a key or button.");
    }

    public static void main(String[] args) 
	{
        Vehicle v = new Car(); 
        v.start();
        v.fuelType();
    }
}