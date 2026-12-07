public class Main {
    public static void main(String[] args){

        System.out.println("==================SHAPE====================");
        Shape green = new Shape();
        System.out.println(green.toString());
        Shape red = new Shape("Red", false);
        System.out.println(red.toString());


        System.out.println(red.getColor());
        System.out.println(red.isFilled());

        red.setColor("Blue");
        red.setFilled(true);
        System.out.println(red.toString());


        System.out.println("=====================================");



        System.out.println("====CIRCLE====");
        Circle circle = new Circle(5);
        Circle circle2 = new Circle();
        circle2.setRadius(10);
        circle2.getRadius();
        Circle circle3 = new Circle(8, "Black", true);

        System.out.println(circle.toString());
        System.out.println("Area: " + circle.getArea());
        System.out.println("Perimeter: " + circle.getPerimeter());
        System.out.println("-----------");
        System.out.println(circle2.toString());
        System.out.println("Area: " + circle2.getArea());
        System.out.println("Perimeter: " + circle2.getPerimeter());
        System.out.println("-----------");
        System.out.println(circle3.toString());
        System.out.println("Area: " + circle3.getArea());
        System.out.println("Perimeter: " + circle3.getPerimeter());


        System.out.println("=====================================");

        System.out.println("=================RECTANGLE====================");

        Rectangle rectangle1 = new Rectangle(3,5);
        System.out.println(rectangle1.toString());
        System.out.println("Area: " + rectangle1.getArea());
        System.out.println("Perimeter: " + rectangle1.getPerimeter());
        Rectangle rectangle2 = new Rectangle();
        rectangle2.setLength(4);
        rectangle2.setWidth(9);
        System.out.println("Width: " + rectangle2.getWidth());
        System.out.println("Length: " + rectangle2.getLength());
        System.out.println(rectangle2.toString());
        System.out.println("Area: " + rectangle2.getArea());
        System.out.println("Perimeter: " + rectangle2.getPerimeter());
        Rectangle rectangle3 = new Rectangle(3,5,"Purple", true);
        System.out.println(rectangle3.toString());


        System.out.println("=================SQUARE====================");

        Square square1 = new Square();
        Square square2 = new Square(5);
        Square square3 = new Square(8, "Black", true);

        System.out.println(square1.toString());
        System.out.println("Area: " + square1.getArea());
        System.out.println("Perimeter: " + square1.getPerimeter());

        System.out.println("-----------");

        System.out.println(square2.toString());
        System.out.println("Side: " + square2.getSide());

        square2.setSide(10);
        System.out.println("Side after update: " + square2.getSide());
        System.out.println(square2.toString());
        System.out.println("Area: " + square2.getArea());
        System.out.println("Perimeter: " + square2.getPerimeter());

        System.out.println("-----------");

        System.out.println(square3.toString());
        System.out.println("Area: " + square3.getArea());
        System.out.println("Perimeter: " + square3.getPerimeter());


    }
}

class Shape {
    private String color;
    private boolean filled;

    public Shape(){
        this.color = "green";
        this.filled = true;
    }
    public Shape(String color, boolean filled){
        this.color = color;
        this.filled = filled;
    }
    public String getColor(){
        return color;
    }
    public boolean isFilled(){
        return filled;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public String toString(){
        String textFilled;
        if (isFilled()){
            textFilled = "filled";
        }else {
            textFilled = "not filled";
        }
        return "A Shape with color of " + getColor() + " and " + textFilled;
    }
}


class Circle extends Shape{
    private double radius = 1.0;

    public Circle(){}
    public Circle(double radius){
        this.radius = radius;
    }
    public Circle(double radius, String color, boolean filled){
        super(color, filled);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea(){

        return radius * radius * Math.PI;
    }
    public double getPerimeter(){
        return radius * Math.PI * 2;
    }

    @Override
    public String toString(){
        return "A circle with radius = " + getRadius() + ", which is a subclass of " + super.toString();
    }
}

class Rectangle extends Shape {
    private double width = 1.0;
    private double length = 1.0;

    public Rectangle(){

    }
    public Rectangle(double width, double length){
        this.width = width;
        this.length = length;
    }
    public Rectangle(double width, double length, String color, boolean filled){
        super(color, filled);
        this.width = width;
        this.length = length;

    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getArea(){

        return width * length ;
    }
    public double getPerimeter(){
        return (width + length) * 2;
    }

    @Override
    public String toString(){
        return "A rectangle with width = " + getWidth() + " length = " + getLength() + ", which is a subclass of " + super.toString();
    }

}


class Square extends Rectangle {

    public Square() {

    }

    public Square(double side) {
        super(side, side);
    }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() {
        return getWidth();
    }

    public void setSide(double side) {
        setWidth(side);
        setLength(side);
    }

    @Override
    public String toString() {
        return "A Square with side=" + getSide()
                + ", which is a subclass of " + super.toString();
    }
}



