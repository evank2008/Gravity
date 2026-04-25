import java.awt.geom.Point2D;
import java.util.ArrayList;

import javax.swing.Timer;

public class PhysicsDoer {
	public ArrayList<PhysObject> objects;
	Display display;
	Timer timer;
	
	int simSecondsPerTick = 30000;
	int ticksPerSecond=24;
	
	
	public PhysicsDoer(Display d) {
		display = d;
		objects = new ArrayList<PhysObject>();
		timer = new Timer(1000/ticksPerSecond, e->tick());
		timer.start();
	}
	void tick() {
		ArrayList<PhysObject> deathList = new ArrayList<PhysObject>();
		for(int i = 0;i<objects.size()-1;i++) {
			for(int j = i+1; j<objects.size();j++) {
				gravitate(objects.get(i),objects.get(j));
			}
		}
		for(PhysObject o: objects) {            
			o.posXKm+=o.speedXMps*simSecondsPerTick;
			o.posYKm+=o.speedYMps*simSecondsPerTick;
			if(Double.isNaN(o.getPos().getX())||Double.isNaN(o.getPos().getY())) {
				deathList.add(o);
				}
		}
		for(PhysObject o: deathList) {
			objects.remove(o);
			System.out.println("removed object");
		}
		display.repaint();
	}
	void gravitate(PhysObject physObject, PhysObject physObject2) {
		
		//TODO this, calculate and apply gravitational force on both objects
		//just calculate it once then apply it to first object then just reverse the direction and apply to obj 2
		double forceN = PhysObject.gravForceN(physObject, physObject2);
		Point2D direction = normalize(subtract(physObject.getPos(), physObject2.getPos()));
		if(physObject.getPos().distance(physObject2.getPos())>2*(physObject.radiusKm+physObject2.radiusKm)) {
		physObject2.applyForce(forceN, direction, simSecondsPerTick);
		physObject.applyForce(forceN, reverse(direction), simSecondsPerTick);
		}
		
	}
	Point2D normalize(Point2D p) {
		double magnitude = Math.sqrt(p.getX()*p.getX()+p.getY()*p.getY());
		return new Point2D.Double(p.getX()/magnitude, p.getY()/magnitude);
	}
	Point2D reverse(Point2D p) {
		return new Point2D.Double(-p.getX(), -p.getY());
	}
	Point2D subtract(Point2D p1, Point2D p2) {
		return new Point2D.Double(p1.getX()-p2.getX(),p1.getY()-p2.getY());
	}
	public void togglePause() {
		if(timer.isRunning()) timer.stop();
		else timer.start();
	}
}
