package dec20inheritance;
public class Gold extends Metal {
	
	private String shape;

	
	public Gold() {
	
	}

	public Gold(String color, String shape) {
		super(color);
		this.shape = shape;
	}
	
	public String getShape() {
		return shape;
	}


	public void setShape(String shape) {
		this.shape = shape;
	}
}

