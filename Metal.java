package dec20inheritance;
import java.util.*;
public class Metal {
	private static Scanner sc = new Scanner(System.in);
		
	private String Color;
	
	public Metal() {
		
	}

	public Metal(String color) {
		super();
		Color = color;
	}
	
	public String getColor() {
		return Color;
	}

	public void setColor(String color) {
		Color = color;
	}

	public void acceptMetalData() {
		System.out.println("Enter Metal Color: ");
		setColor(sc.next());
	}
	
	public void showMetalData() {
		System.out.println("Metal Color: " + getColor());
	}
}
	
	
	
	
	
