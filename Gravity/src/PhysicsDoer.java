import java.util.ArrayList;

import javax.swing.Timer;

public class PhysicsDoer {
	public ArrayList<PhysObject> objects;
	Display display;
	Timer timer;
	
	int simSecondsPerTick = 1000;
	int ticksPerSecond=24;
	
	
	public PhysicsDoer(Display d) {
		display = d;
		objects = new ArrayList<PhysObject>();
		timer = new Timer(1000/ticksPerSecond, e->tick());
		timer.start();
	}
	void tick() { 
		for(int i = 0;i<objects.size()-1;i++) {
			for(int j = i+1; j<objects.size();j++) {
				gravitate(objects.get(i),objects.get(j));
			}
		}
		for(PhysObject o: objects) {             //1000 to convert meters to km
			o.posXKm+=o.speedXMps*simSecondsPerTick*1000;
			o.posYKm+=o.speedYMps*simSecondsPerTick*1000;
		}
	}
	void gravitate(PhysObject physObject, PhysObject physObject2) {
		//TODO this, calculate and apply gravitational force on both objects
		//just calculate it once then apply it to first object then just reverse the direction and apply to obj 2
		
	}
}
