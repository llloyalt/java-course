package lesson02.task1;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);

        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);

        System.out.println("Расстояние от p1 до p2 = " + p1.distanceTo(p2));

        Point p3 = new Point(3, 4);
        System.out.println("p2.equals(p3) = " + p2.equals(p3));
        System.out.println("hashCode равны = " + (p2.hashCode() == p3.hashCode()));
        System.out.println("p1.equals(p2) = " + p1.equals(p2));

        System.out.println("Создано точек: " + Point.getCount());
    }
}