package prl.dayfive;
abstract class Shape_Example{
	
	abstract void draw(); //functionality or declaration

}

class Square extends Shape_Example{
	
	void draw() {
		System.out.println("Drawing a square");
	}
	

public class nonaccessmodifiers_Abstraction {

	public static void main(String[] args) {
		Square s = new Square();
		s.draw();
		
	}

	}

}
