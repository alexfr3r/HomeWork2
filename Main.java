package practiceStatic;

public class Main {
    public static void main(String[] args) {
        // создали переменную
        // присвоили переменной экземпляр класса Студент
        // вызваз дефолтный конструктор

        System.out.println(Student.studentCount);

        Student petya = new Student(18, "Petya");
        System.out.println(Student.studentCount);

        Student kolya = new Student(20, "Kolya");
        System.out.println(Student.studentCount);

        //System.out.println(petya.age);
        //System.out.println(kolya.age);
        //System.out.println(Student.maxYears);

        //Student.printMaxYears();

        //final int a = 1;

        Company employeeOne = new Company(1, "Petya");
        Company employeeTwo = new Company(2, "Kolya");
        Company.printCompanyName();
        System.out.println(employeeTwo.companyName);
        Company.companyName = "Pepsi";
        Company.printCompanyName();
        System.out.println(employeeOne.companyName);

        System.out.println(MathConstants.calculateCircleArea(5));
        System.out.println(MathConstants.calculateCircumference(5));
        System.out.println(MathConstants.calculateExponentialGrowth(1000, 0.05, 10));

        University student1 = new University(101, "Petya");
        University student2 = new University(102, "Vasya");
        University student3 = new University(103, "Kolya");
        University.changeUniversityName("ENGECON");
        student1.printStudentInfo();
        student2.printStudentInfo();
        student3.printStudentInfo();

        GameSettings gta6 = new GameSettings("GTA 6 ", 10);
        GameSettings gta5 = new GameSettings("GTA 5 ", 30);
        GameSettings.setMaxPlayers(100);
        gta6.addPlayer();
        gta6.addPlayer();
        gta6.addPlayer();
        gta5.addPlayer();
        gta5.addPlayer();
        gta5.addPlayer();
        gta5.printGameStatus();
        gta6.printGameStatus();

        Person person1 = new Person("Petrov", "Ivan", "123-123");
        Person person2 = new Person("Sidorov", "Kolay", "233-233");
        person1.setLastName("Vasya");
        person1.printPersonInfo();
        person2.printPersonInfo();


    }
}
