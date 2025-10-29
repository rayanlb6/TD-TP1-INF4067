public class LSP_eronne{
static class Rectangle {
	private int width;
	private int height;
	
	public int getArea(){
		return width * height;
	}
	public void setWidth(int width){
		this.width= width;
	}
	public void setHeight(int height){
		this.height= height;
	}
}
static class Square extends Rectangle {
	@Override
	public void setWidth(int width){
		super.setWidth(width);
		super.setHeight(width);
	}
	@Override
	public void setHeight(int height){
		super.setWidth(height);
		super.setHeight(height);
	}
}

public static void main(String[] args){
	Rectangle rectangle = new Rectangle();
	rectangle.setWidth(5);
	rectangle.setHeight(4);
	System.out.println("Aire du Rectangle =" + rectangle.getArea());
	
	Rectangle rectangle1 = new Square();
	rectangle1.setWidth(5);
	rectangle1.setHeight(4);
	System.out.println("Aire du Rectangle =" + rectangle1.getArea());
	
}}
