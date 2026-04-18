import javax.swing.*;
public class Gravity {

	JFrame frame;
	Display display;
	public static final int WIDTH=800, HEIGHT=600;
	public static void main(String[] args) {
		
		new Gravity();
	}
	public Gravity() {
		frame = new JFrame();
		display = new Display();
		frame.add(display);
		
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}
