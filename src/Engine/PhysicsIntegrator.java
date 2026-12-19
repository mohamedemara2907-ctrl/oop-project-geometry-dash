package Engine;

import java.awt.geom.Point2D;

public class PhysicsIntegrator {
    private double gravity;

    public PhysicsIntegrator(double gravity){
        this.gravity = gravity;
    }

    public void modifyVelocityY(Point2D velocity, double acceleration, double dt) {
        double newVelocityY = velocity.getY() + (acceleration + gravity) * dt;
        velocity.setLocation(velocity.getX(), newVelocityY);
    }
    public double getGravity(){
        return gravity;
    }
    public void invertGravity(){
        gravity = -gravity;
    }

}
