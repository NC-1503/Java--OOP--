public class Circle {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }
    //DT
    double area() {
        return Math.PI * radius * radius;
    }
    //CV
    double circumference() {
        return 2 * Math.PI * radius;
    }
    //main
    public static void main(String[] args) {
        Circle[] circles = {
                new Circle(3.0),
                new Circle(5.0),
                new Circle(7.5),
        };
        double totalArea = 0;
        for (int i = 0; i < circles.length; i++) {
            System.out.println("--- Hình tròn " + (i + 1) + " ---");
            System.out.printf("Bán kính      : %.1f%n", circles[i].radius);
            System.out.printf("Diện tích     : %.2f%n", circles[i].area());
            System.out.printf("Chu vi        : %.2f%n", circles[i].circumference());
            System.out.println();

            totalArea += circles[i].area();
        }
        System.out.printf("Tổng diện tích: %.2f%n", totalArea);
    }
}
