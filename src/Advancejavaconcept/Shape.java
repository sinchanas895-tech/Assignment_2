package Advancejavaconcept;

abstract class Shape {
    abstract void area(int x);
}
class Circle extends Shape{
    @Override
    void area(int r) {

        System.out.println(Math.PI*Math.pow(r,2));
    }
}
class Main{
    public static void main(String[] args) {
        Circle circle = new Circle();
        circle.area(6);

    }
}
