package dec20inheritance;
import java.util.*;

public class MetalMain {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Gold g = new Gold();
		System.out.println("*****Metal Details*****");
		System.out.print("Enter Metal Color: ");
		g.setColor(sc.next());
		System.out.print("Enter Metal Shape: ");
		g.setShape(sc.next());
		
		System.out.println();
		System.out.println("Metal Color: "+ g.getColor());
		System.out.println("Metal Shape: "+ g.getShape());
		sc.close();
	}
}
