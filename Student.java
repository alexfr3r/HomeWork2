package practiceStatic;

public class Student {
    final static int MAX_YEARS = 11;
    static int studentCount ;

    static {
        studentCount = 0;
    }

    int age;
    String name;

    Student(int someAge, String someName) {
        this.age = someAge;
        this.name = someName;
        studentCount++; // инкремент, увеличение значения на один
    }

    int getAge() {
        return this.age;
    }

    static int getMaxYears() {
        return MAX_YEARS;
    }

    static void printMaxYears() {
        System.out.println(MAX_YEARS);
    }
}
