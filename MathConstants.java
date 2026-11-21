package practiceStatic;

public class MathConstants {

    // поля
    static final double PI = 3.14159;
    static final double E = 2.71828;

    // Площадь круга: S = PI * r^2;
    public static double calculateCircleArea(double r) {
        return PI * r * r;
    }

    // Длина окружности: L = 2 * PI * r;
    public static double calculateCircumference(double r) {
        return 2 * PI * r;
    }

    // Рост
    public static double calculateExponentialGrowth(double initialValue, double rate, double time) {
        return initialValue * Math.pow(E, rate * time);
    }


}
