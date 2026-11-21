package practiceStatic;

public class Company {
    // поля
    static String companyName = "Coca Cola";
    final int employeeID;
    String employeeName;

    // конструктор
    Company (int employeeID, String employeeName) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
    }

    // статический метод
    static void printCompanyName() {
        System.out.println(Company.companyName);
    }

    // getter and settter for employeeName
    String getEmployeeName() {
        return this.employeeName;
    }

    void setEmployeeName(String newEmployeeName) {
        this.employeeName = newEmployeeName;
    }





}
