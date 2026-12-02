
public class Calculator {

    static int add(int a, int b) {
        System.out.println("Two int values");
        return a + b;
    }

    static double add(double a, double b) {
        System.out.println("Two double values");
        return a + b;
    }

    static double add(int a, double b) {
        System.out.println("Int and double values");
        return a + b;
    }

    static int add(int a, int b, int c) {
        System.out.println("Three values");
        return a + b + c;
    }

    static int add(int... numbers) {
        System.out.println("Varargs method");
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        return sum;
    }

    static double area(double radius) {
        System.out.println("Circle area");
        return 3.14 * radius * radius;
    }

    static double area(double length, double width) {
        System.out.println("Rectangle area");
        return length * width;
    }

    static double area(double base, double height, boolean triangle) {
        System.out.println("Triangle area");
        return 0.5 * base * height;
    }

    public static void main(String[] args) {

        System.out.println(add(10, 20));
        System.out.println(add(5.5, 2.5));
        System.out.println(add(5, 10.5));
        System.out.println(add(1, 2, 3));
        System.out.println(add(1, 2, 3, 4));
        System.out.println(add());

        System.out.println(add(5, 10L));
        System.out.println(add('a', 1));

        System.out.println(area(5));
        System.out.println(area(10, 5));
        System.out.println(area(10, 5, true));
    }
}
