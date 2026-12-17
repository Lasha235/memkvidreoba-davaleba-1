package dav2;

public class Main {
    public static void main(String[] args) {

        Circle circle = new Circle(5);

        System.out.println("წრეწირი: ");
        System.out.println("ფართობი: " + circle.getArea());
        System.out.println("პერიმეტრი: " + circle.getPerimeter());


        Rectangle rectangle = new Rectangle(4, 6);

        System.out.println("\nმართკუთხედი: ");
        System.out.println("ფართობი: " + rectangle.getArea());
        System.out.println("პერიმეტრი: " + rectangle.getPerimeter());
        System.out.println("დიაგონალი: " + rectangle.getDiagonal());


        Triangle triangle = new Triangle(3, 4, 5);

        System.out.println("\nსამკუთხედი: ");
        System.out.println("ფართობი: " + triangle.getArea());
        System.out.println("პერიმეტრი: " + triangle.getPerimeter());
    }
}
