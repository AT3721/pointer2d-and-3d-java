package src;

public class Main {
    public static void main(String[] args) {
        System.out.println("Test 2D: ");
        Point2D p2d = new Point2D();
        System.out.println(p2d);

        p2d = new Point2D(1, 2);
        System.out.println(p2d);

        System.out.println("Test 3D: ");

        Point3D p3d = new Point3D();
        System.out.println(p3d);

        p3d = new Point3D(3);
        System.out.println(p3d);

        p3d = new Point3D(4, 5, 6);
        System.out.println(p3d);

    }
}
