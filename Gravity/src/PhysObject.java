import java.awt.Point;
import java.awt.geom.Point2D;

public class PhysObject {

	
	int posXKm, posYKm, speedXMps, speedYMps;
	int massKg;
	int radiusKm;
	
	public PhysObject(int mass, int radius, int posx, int posy) {
		this(mass, radius, posx, posy, 0, 0);
	}
	public PhysObject(int mass, int radius, int posx, int posy, int vx, int vy) {
	posXKm = posx;
	posYKm = posy;
	speedXMps = vx;
	speedYMps = vy;
	massKg = mass;
	radiusKm=radius;
	
	}
	public static double gravForceN(PhysObject ob1, PhysObject ob2) {
		//newtons
		return 0.00001*6.6743*ob1.massKg*ob2.massKg/getDistanceSq(ob1,ob2);
		
		//kg squared over km squared = 10^-6 * kg^2/m^2
		//off by factor of 10^-5
	}
	public static double getDistance(PhysObject ob1, PhysObject ob2) {
		return Point2D.Double.distance(ob1.posXKm, ob1.posYKm, ob2.posXKm, ob2.posYKm);
	}
	public static double getDistanceSq(PhysObject ob1, PhysObject ob2) { //kilometers squared
		return Point2D.Double.distanceSq(ob1.posXKm, ob1.posYKm, ob2.posXKm, ob2.posYKm);
	}
	public void applyForce(double forceN, Point2D.Double direction, double dt) {
		//assume direction is a unit vector
		double a = forceN/massKg;
		double aX = a*direction.x;
		double aY = a*direction.y;
		double dvx = aX*dt;
		double dvy = aY*dt;
		speedXMps +=dvx;
		speedYMps +=dvy;
	}
	
}
