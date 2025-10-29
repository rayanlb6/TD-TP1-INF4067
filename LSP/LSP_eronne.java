class Rectangle {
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
class Square extends Rectangle {
	@Override
	public void setWidth(int width){
		super.setWidth(width);
		super.setHeight(height);
	}
	@Override
	public void setHeight(int height){
		super.setWidth(width);
		super.setHeight(height);
	}
}

public static void main(String[] args){
	Rectangle rectangle = new Rectangle();
	rectangle.setWidth(5);
	rectangle.setHeight(4);
	System.out.println("Aire du Rectangle =" + rectangle.getArea());
	
	Rectangle rectangle1 = new Rectangle();
	rectangle.setWidth(5);
	rectangle.setHeight(4);
	System.out.println("Aire du Rectangle =" + rectangle.getArea());
	
}
