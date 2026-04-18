import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.*;
public class Display extends JPanel implements MouseListener{

	public static int kmPerPixel=1000;
	PhysicsDoer physics;
	boolean addMode = true;
	public Display() {
		super();
		setPreferredSize(new Dimension(Gravity.WIDTH,Gravity.HEIGHT));
		this.addMouseListener(this);
		physics = new PhysicsDoer(this);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		//1 = left, 3 = right
		if(e.getButton()==1) {
			if(addMode) {
				Point simPoint = screenToSim(e.getPoint());
				System.out.println("x: "+simPoint.x+" km, y: "+simPoint.y+" km");
				
				physics.objects.add(new PhysObject(1000000, 10000, simPoint.x, simPoint.y));
				
			} else {
				
			}
		} else {
			addMode=!addMode;
			System.out.println("now in "+(addMode?"ADD":"MOVE")+" mode");
		}
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	public static Point screenToSim(Point screenPoint) {
		Point p = new Point(screenPoint);
		p.x*=kmPerPixel;
		p.y*=kmPerPixel;
		return p;
		}
	public static Point simToScreen(Point simPoint) {
		Point p = new Point(simPoint);
		p.x/=kmPerPixel;
		p.y/=kmPerPixel;
		return p;
		}
}
