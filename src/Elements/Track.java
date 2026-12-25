package Elements;

import java.util.Objects;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.BlendMode;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;

public class Track {
  private static final double HEIGHT_RATIO = 0.25;

  private Image image;
  private Color tintColor;
  private double scrollX;
  private double scrollSpeed;

  public Track(int trackId, Color tintColor, double scrollSpeed) {
    this.tintColor = tintColor;
    this.scrollSpeed = scrollSpeed;
    this.scrollX = 0;
    setTrack(trackId);
  }

  public void setTrack(int trackId) {
    String path = "/images/tracks/track-" + trackId + ".png";
    this.image = new Image(Objects.requireNonNull(
        getClass().getResourceAsStream(path),
        "Track not found: " + path));
  }

  public void update(double dt) {
    scrollX += scrollSpeed * dt;
  }

  public void render(GraphicsContext gc, double width, double height) {
    if (width <= 0 || height <= 0)
      return;

    double y = getTopY(height);
    double tileHeight = height - y;
    double tileWidth = image.getWidth() * (tileHeight / image.getHeight());
    double offset = ((scrollX % tileWidth) + tileWidth) % tileWidth;

    for (double x = -offset; x < width; x += tileWidth) {
      gc.drawImage(image, x, y, tileWidth, tileHeight);
    }

    gc.setGlobalBlendMode(BlendMode.MULTIPLY);
    gc.setFill(tintColor);
    gc.fillRect(0, y, width, tileHeight);
    gc.setGlobalBlendMode(BlendMode.SRC_OVER);

    drawTopBar(gc, width, y, height);
  }

  private void drawTopBar(GraphicsContext gc, double width, double y, double height) {
    double barHeight = height * 0.004;
    double glowHeight = height * 0.015;
    int glowSteps = 16;
    double stepHeight = glowHeight / glowSteps;
    Color clear = Color.rgb(255, 255, 255, 0);

    // fade out to both sides
    gc.setFill(new LinearGradient(0, 0, width, 0, false, CycleMethod.NO_CYCLE,
        new Stop(0, clear), new Stop(0.25, Color.WHITE),
        new Stop(0.75, Color.WHITE), new Stop(1, clear)));

    // glow gets weaker further from the bar
    for (int i = 0; i < glowSteps; i++) {
      gc.setGlobalAlpha(0.7 * (1 - (i + 0.5) / glowSteps));
      gc.fillRect(0, y - (i + 1) * stepHeight, width, stepHeight);
      gc.fillRect(0, y + barHeight + i * stepHeight, width, stepHeight);
    }

    gc.setGlobalAlpha(1);
    gc.fillRect(0, y, width, barHeight);
  }

  public double getTopY(double height) {
    return height * (1 - HEIGHT_RATIO);
  }

  public void setColor(Color tintColor) {
    this.tintColor = tintColor;
  }

  public void setScrollSpeed(double scrollSpeed) {
    this.scrollSpeed = scrollSpeed;
  }

  public void reset() {
    this.scrollX = 0;
  }
}
