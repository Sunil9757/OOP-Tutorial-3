
abstract class Student_Data {
    String name;
    int creditHours;

    Student_Data(String name, int creditHours) {
        this.name = name;
        this.creditHours = creditHours;
    }

    public abstract double calculateFee();

    public void displayInfo() {
        System.out.println("Name: " + name + ", Fee: $" + calculateFee());
    }
}

class Undergraduate extends Student_Data {
    Undergraduate(String name, int creditHours) {
        super(name, creditHours);
    }

    @Override
    public double calculateFee() {
        return creditHours * 200.00; // $200 per credit
    }
}

class Graduate extends Student_Data {
    Graduate(String name, int creditHours) {
        super(name, creditHours);
    }

    @Override
    public double calculateFee() {
        return creditHours * 350.00 + 800.00; // $350/credit + $800 research fee
    }
}

public class Fee {
    public static void main(String[] args) {
        Student_Data[] students = {
                new Undergraduate("Alice", 15),
                new Graduate("Bob", 9)
        };

        for (Student_Data s : students)
            s.displayInfo();
    }
}