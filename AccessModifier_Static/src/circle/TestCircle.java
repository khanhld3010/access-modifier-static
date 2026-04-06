package circle;

public class TestCircle {
    Circle circle1 = new Circle();
    Circle circle2 = new Circle(15);

    public void display() {
        System.out.println("Circle 1 radius: " + circle1.getRadius());
        System.out.println("Circle 1 radius: " + circle1.getArea());
        System.out.println("Circle 2 radius: " + circle2.getRadius());
        System.out.println("Circle 2 radius: " + circle2.getArea());
    }



}
