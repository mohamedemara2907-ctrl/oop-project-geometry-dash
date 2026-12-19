package Level;

import Elements.TrackElement;

import java.util.List;

public class ObstacleCourseTrack {
    private List<TrackElement> obstacles;
    public ObstacleCourseTrack(List<TrackElement> obstacles) {
        this.obstacles = obstacles;
    }

    public void addTrackElement(TrackElement element){
        obstacles.add(element);
    }
    public void removeTrackElement(TrackElement element){
        obstacles.remove(element);
    }

    public void scrollTrack(double speed){
        for(TrackElement element : obstacles){
            element.scrollTrack(speed);
        }
    }
    public List<TrackElement> getObstacles(){
        return obstacles;
    }
}
