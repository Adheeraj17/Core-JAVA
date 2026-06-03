//Multilevel inheritance
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
    }
}

class Student extends Person {
    int rollNo;

    Student(String name, int rollNo) {
        super(name);
        this.rollNo = rollNo;
    }

    void displayStudent() {
        displayPerson();
        System.out.println("Roll No: " + rollNo);
    }
}

class Marks extends Student {
    int marks;

    Marks(String name, int rollNo, int marks) {
        super(name, rollNo);
        this.marks = marks;
    }

    void displayMarks() {
        displayStudent();
        System.out.println("Marks: " + marks);
    }

    public static void main(String[] args) 
	{
        Marks m = new Marks("Ravi", 101, 95);
        m.displayMarks();
    }
}