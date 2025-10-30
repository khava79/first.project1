public class MathOperations {

    public static void main(String[] args) {
        int sum1 = add(45, 78);
        System.out.println("Результат сложения " + sum1);

        int subs1 = substruct(780, 430);
        System.out.println("Результат разницы двух чисел " + subs1);

        int mult = multiply(23, 88);
        System.out.println("Результат произведения двух чисел " + mult);

        double div1 = divide(75, 2);
        System.out.println("Результат деления двух чисел " + div1);

        int max1 = findMax(788, 56);
        System.out.println("Результат нахождения максимума двух чисел " + max1);

        int diff1 = difference(97, 39);
        System.out.println("Результат нахождения разницы между двумя числами " + diff1);

        int sq1 = squareArea(8);
        System.out.println("Результат нахождения площади квадрата " + sq1);

        int sqp1 = squarePerimeter(6);
        System.out.println("Результат нахождения периметра квадрата " + sqp1);

        double sec1 = convertSecondsToMinutes(480);
        System.out.println("Результат перевода секунд в минуты " + sec1);

        double avsp1 = averageSpeed(2000, 8);
        System.out.println("Результат вычисления средней скорости " + avsp1);
        double avsp2 = averageSpeed(400, 1.5);
        System.out.println("Результат вычисления средней скорости " + avsp2);

        double hyp1 = findHypotenuse(3, 4);
        System.out.println("Результат нахождения гипотенузы " + hyp1);
        double hyp2 = findHypotenuse(9, 12);
        System.out.println("Результат нахождения гипотенузы " + hyp2);
        double hyp3 = findHypotenuse(7, 24);
        System.out.println("Результат нахождения гипотенузы " + hyp3);

        double rad1 = circleCircumference(8);
        System.out.println("Результат нахождения длины окружности " + rad1);
        double rad2 = circleCircumference(4);
        System.out.println("Результат нахождения длины окружности " + rad2);
        double rad3 = circleCircumference(3);
        System.out.println("Результат нахождения длины окружности " + rad3);

        double perc1 = calculatePercentage(200, 4);
        System.out.println("Результат вычисления процентов " + perc1);

        double cels1 = celsiusToFahrenheit(15);
        System.out.println("Результат перевода температуры " + cels1);

        double fah1 = fahrenheitToCelsius(98);
        System.out.println("Результат перевода температуры " + fah1);

    }


    public static int add(int x, int y) {
        return x + y;
    }
    public static int substruct(int x, int y) {
        return x - y;
    }
    public static int multiply(int x, int y) {
        int mult = x * y;
        return mult;
    }
    public static double divide(double x, double y) {
        return x / (double)y;
    }
    public static int findMax(int a, int b) {
        return Math.max(a, b);
    }
    public static int difference(int x, int y) {
        return Math.abs(x - y);
    }
    public static int squareArea(int side) {
        return side * side;
    }
    public static int squarePerimeter(int side) {
        return 4 * side;
    }
    public static double convertSecondsToMinutes(double seconds) {
        return seconds / 60.0;
    }
    public static double averageSpeed(double distance, double time) {
        return distance / time;
    }
    public static double findHypotenuse(double a, double b) {
        return Math.sqrt(a * a + b * b);
    }
    public static double circleCircumference(double radius) {
        return 2 * Math.PI * radius;
    }
    public static double calculatePercentage(double total, double part) {
        return (part / total) * 100;
    }
    public static double celsiusToFahrenheit(double C) {
        return C * 9 / 5 + 32;
    }
    public static double fahrenheitToCelsius(double F) {
        return (F - 32) * 5 / 9;
    }


}
