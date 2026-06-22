class Attendance {
    public double calculateAttendance(int attended, int total) {
        return (attended * 100.0) / total;
    }
}

class EngineeringAttendance extends Attendance {
    @Override
    public double calculateAttendance(int attended, int total) {
        return (attended * 100.0) / total;
    }
}

class MedicalAttendance extends Attendance {
    @Override
    public double calculateAttendance(int attended, int total) {
        return (attended * 100.0) / total;
    }
}

public class Attendance_Percentage {
    public static void main(String[] args) {
        Attendance eng = new EngineeringAttendance();
        Attendance med = new MedicalAttendance();

        System.out.println("Engineering: " +
                eng.calculateAttendance(40, 50) + "%");

        System.out.println("Medical: " +
                med.calculateAttendance(45, 50) + "%");
    }
}
