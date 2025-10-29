public class OCP_correct{
interface Shape{
	double calculateArea();
}

static class Rectangle implements Shape {
	private double width;
	private double height;
	public Rectangle(double width,double height){
		this.width=width;
		this.height=height;
	}
	@Override
	public double calculateArea(){
		return width * height;
	}
	public double getWidth(){
		return width;
	}
	public double getHeight(){
		return height;
	}
}
class Circle implements Shape {
	private double radius;
	public Circle(double radius){
		this.radius=radius;
	}
	@Override
	public double calculateArea(){
		return Math.PI*radius*radius;
	}
	public double getRadius(){
		return radius;
	}
}

class AreaCalculator2 {
	public double calculateArea(Shape shape){
		return shape.calculateArea();
	}
}

public static void main(String[] args){
	Shape shape = new Rectangle(4,3);
	System.out.println("Area = '" + shape.calculateArea() +"'");
}
}
