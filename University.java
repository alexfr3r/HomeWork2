package practiceStatic;

public class University {
    // поля
    static String universityName;
    final int studentID;
    String studenName;

    // конструктор
    University (int studentID, String studentName) {
        this.studentID = studentID;
        this.studenName = studentName;
    }

    // static method
    public static void changeUniversityName(String newName) {
        University.universityName = newName;
    }

    // getter for studentName
    String getStudenName() {
        return this.studenName;
    }

    public void printStudentInfo() {
        System.out.println(this.studenName + this.studentID + University.universityName);
    }


}
