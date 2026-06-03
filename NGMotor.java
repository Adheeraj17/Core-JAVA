//Hierarchical Inheritance
class Vehicle {
    String brand;

    Vehicle(String brand) {
        this.brand = brand;
    }

    void displayVehicle() {
        System.out.println("Brand: " + brand);
    }
}

class GMotor extends Vehicle {
    int gears;

    GMotor(String brand, int gears) {
        super(brand);
        this.gears = gears;
    }

    void displayGMotor() {
        displayVehicle();
        System.out.println("Gears: " + gears);
    }
}

class NGMotor extends Vehicle 
{
    String type;
    NGMotor(String brand, String type) {
        super(brand);
        this.type = type;
    }

    void displayNGMotor() {
        displayVehicle();
        System.out.println("Type: " + type);
    }

    public static void main(String[] args) 
	{
        GMotor g = new GMotor("Hero", 5);
        NGMotor n = new NGMotor("Ola", "Electric");
        g.displayGMotor();
        System.out.println();  
        n.displayNGMotor();
    }
}