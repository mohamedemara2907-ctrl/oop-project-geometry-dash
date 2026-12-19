package Engine;
import Elements.TrackElement;
import Vehicles.PlayerVehicle;

import java.awt.geom.Area;

public class CollisionEngine {
    public boolean checkAABBCollision(PlayerVehicle v, TrackElement e){
        if ((v.getCollisionHitBox()) == null || (e.getHitBox()) == null){
            return false;
        } else if ((v.getCollisionHitBox()).getBounds2D().intersects(e.getHitBox().getBounds2D())){
            return true;
        } else {
            return false;
        }
    }
    public boolean checkPolygonCollision(PlayerVehicle v, TrackElement e){
        if (!checkAABBCollision(v, e)){
            return false;
        }
        Area PlayerArea = new Area(v.getCollisionHitBox());
        Area TrackArea = new Area(e.getHitBox());
        PlayerArea.intersect(TrackArea);
        return !PlayerArea.isEmpty();
    }
}
