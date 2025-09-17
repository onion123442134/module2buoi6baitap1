public class TestShape {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        Circle c2 = new Circle(2.5, "blue");

        System.out.println(c1);
        System.out.println(c2);

        Cylinder cy1 = new Cylinder();
        Cylinder cy2 = new Cylinder(3.0,"green",5.0);

        System.out.println(cy1);
        System.out.println(cy2);
    }
}
