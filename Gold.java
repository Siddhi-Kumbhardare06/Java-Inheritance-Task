package dec20inheritance;
import java.util.*;
public class Gold extends Metal {
	private Scanner sc = new Scanner(System.in);
	
	private String Shape;

	
	public Gold() {
	
	}


	public Gold(String shape) {
		super();
		Shape = shape;
	}


	public String getShape() {
		return Shape;
	}


	public void setShape(String shape) {
		Shape = shape;
	}

	public void acceptGoldData() {
		acceptMetalData();
		System.out.println("Enter Metal Shape: ");
		setShape(sc.next());
	}
	
	public void showGoldData() {
		showMetalData();
		System.out.println("Metal Shape: " + getShape());
	}
}

