package elcblc;



class Circle{
	int radius;
	Circle(int radius){
		this.radius=radius;
	}
	public void area() {
		System.out.println("area of a circle:"+ Math.PI*radius*radius);
	}
}
