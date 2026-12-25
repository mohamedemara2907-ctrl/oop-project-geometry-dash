package Elements;

import java.util.Objects;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.BlendMode;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Background {
  private Image image;
  private Color tintColor;
  private double scrollX;
  private double scrollSpeed;

  public Background(int backgroundId, Color tintColor, double scrollSpeed) {
    this.tintColor = tintColor;
    this.scrollSpeed = scrollSpeed;
    this.scrollX = 0;
    setBackground(backgroundId);
  }

  public void setBackground(int backgroundId) {
    String path = "/images/backgrounds/background-" + backgroundId + ".png";
    this.image = new Image(Objects.requireNonNull(
        getClass().getResourceAsStream(path),
        "Background not found: " + path));
  }

  public void update(double dt) {
    scrollX += scrollSpeed * dt;
  }

  public void render(GraphicsContext gc, double width, double height) {
    if (width <= 0 || height <= 0)
      return;

    double tileWidth = image.getWidth() * (height / image.getHeight());
    double offset = ((scrollX % tileWidth) + tileWidth) % tileWidth;

    for (double x = -offset; x < width; x += tileWidth) {
      gc.drawImage(image, x, 0, tileWidth, height);
    }

    gc.setGlobalBlendMode(BlendMode.MULTIPLY);
    gc.setFill(tintColor);
    gc.fillRect(0, 0, width, height);
    gc.setGlobalBlendMode(BlendMode.SRC_OVER);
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
