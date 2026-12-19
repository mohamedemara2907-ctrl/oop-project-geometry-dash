package Level;

import Elements.TrackElement;

import java.util.ArrayList;
import java.util.List;
public class Level {
    private int levelId;
    private double scrollSpeed;
    private double levelLength;
    private ObstacleCourseTrack track;

    public Level(int levelId, double scrollSpeed, double levelLength,  ObstacleCourseTrack track) {
        this.levelId = levelId;
        this.scrollSpeed = scrollSpeed;
        this.levelLength = levelLength;
        this.track = track;
    }
    public Level(List<TrackElement> trackElements, int levelId, double scrollSpeed, double levelLength) {
       this(levelId, scrollSpeed, levelLength, new ObstacleCourseTrack(trackElements));
    }
    public Level(int levelId, double scrollSpeed, double levelLength) {
        this(levelId, scrollSpeed, levelLength, new ObstacleCourseTrack(new ArrayList<>()));
    }

    public void updateScrollSpeed(double scrollSpeed){
        this.scrollSpeed = scrollSpeed;
    }
    public boolean checkLevelWin(double distanceTraveled){
        if (distanceTraveled>=levelLength){
            return true;
        }
        else {
            return false;
        }
    }
    public int getLevelId() {
        return levelId;
    }
    public double getScrollSpeed() {
        return scrollSpeed;
    }
    public double getLevelLength() {
        return levelLength;
    }
    public ObstacleCourseTrack getTrack() {
        return track;
    }

}
