// Final keyword
final class College {
    void showCollege() {
        System.out.println("College: ABC Engineering College");
    }
}

class Student4 
{
    final int ID = 101;
    final void display() {
        System.out.println("Student ID: " + ID);
    }

    public static void main(String[] args) {

        Student4 s = new Student4();
        s.display();
        College c = new College();
        c.showCollege();
    }
}