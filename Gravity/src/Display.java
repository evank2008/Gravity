import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.geom.Point2D;
import java.awt.Graphics;

import javax.swing.*;
public class Display extends JPanel implements MouseListener, KeyListener{
boolean left = true;
	public static int kmPerPixel=1000;
	PhysicsDoer physics;
	boolean addMode = true;
	public Display() {
		super();
		setPreferredSize(new Dimension(Gravity.WIDTH,Gravity.HEIGHT));
		setFocusable(true);
		requestFocusInWindow();
		this.addMouseListener(this);
		this.addKeyListener(this);
		physics = new PhysicsDoer(this);
	}

	
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		//1 = left, 3 = right
		if(e.getButton()==1) {
			if(addMode) {
				Point simPoint = screenToSim(e.getPoint());
				int i = left?-1:1;
				left=!left;
				physics.objects.add(new PhysObject(1000000, 10000, simPoint.x, simPoint.y,0.00*i,0));
				repaint();
			} else {
				
			}
		} else {
			//addMode=!addMode;
			//System.out.println("now in "+(addMode?"ADD":"MOVE")+" mode");
			
			Point simPoint = screenToSim(e.getPoint());
			System.out.println("x: "+simPoint.x+" km, y: "+simPoint.y+" km");
			
			physics.objects.add(new PhysObject(100000000, 30000, simPoint.x, simPoint.y));
			repaint();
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
	public static Point simToScreen(Point2D simPoint) {

		return new Point((int)(simPoint.getX()/kmPerPixel),(int) (simPoint.getY()/kmPerPixel));
		}
	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		for(PhysObject pobj: physics.objects) {
			g.setColor(Color.red);
			Point pos = simToScreen(new Point2D.Double(pobj.posXKm-pobj.radiusKm,pobj.posYKm-pobj.radiusKm));
			//the pobj's point tracks its center but to draw you need top left, add radius offset
			int diameterScreen = pobj.radiusKm*2/kmPerPixel;
			g.fillOval(pos.x, pos.y, diameterScreen, diameterScreen);
					
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		switch(e.getKeyChar()) {
		case ' ':
			physics.togglePause();
			break;
		case 'd':
			for(PhysObject p: physics.objects) {
				System.out.println(p.toString());
			}
			break;
		}
	}

	@Override
	public void keyPressed(KeyEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}
