package Elements;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

/**
 * Icon of the player. Works for cube, ball, ship, ufo, wave, swing and jetpack.
 * Robot and spider are made of moving parts and are not supported yet.
 */
public class PlayerIcon {
  private String mode;
  private int iconId;
  private Color primaryColor;
  private Color secondaryColor;
  private final List<Layer> layers = new ArrayList<>();
  private double baseWidth;

  public PlayerIcon(String mode, int iconId, Color primaryColor, Color secondaryColor) {
    this.primaryColor = primaryColor;
    this.secondaryColor = secondaryColor;
    setIcon(mode, iconId);
  }

  public void setIcon(String mode, int iconId) {
    if (mode.equals("robot") || mode.equals("spider"))
      throw new IllegalArgumentException("Icon mode not supported yet: " + mode);

    this.mode = mode;
    this.iconId = iconId;
    loadLayers();
  }

  public void setColors(Color primaryColor, Color secondaryColor) {
    this.primaryColor = primaryColor;
    this.secondaryColor = secondaryColor;
    loadLayers();
  }

  /** Draws the icon with its center at (x, y). size is the width of the main part. */
  public void render(GraphicsContext gc, double x, double y, double size, double rotationAngle) {
    double scale = size / baseWidth;

    gc.save();
    gc.translate(x, y);
    gc.rotate(rotationAngle);
    for (Layer layer : layers) {
      double width = layer.image.getWidth() * scale;
      double height = layer.image.getHeight() * scale;
      gc.drawImage(layer.image,
          layer.offsetX * scale - width / 2,
          -layer.offsetY * scale - height / 2,
          width, height);
    }
    gc.restore();
  }

  private void loadLayers() {
    String path = "/images/playericons/" + mode + "/" + mode + "-" + iconId;
    Image sheet;
    Map<String, Element> frames;
    try (InputStream png = getClass().getResourceAsStream(path + ".png");
        InputStream plist = getClass().getResourceAsStream(path + ".plist")) {
      sheet = new Image(Objects.requireNonNull(png, "Icon not found: " + path + ".png"));
      frames = readFrames(Objects.requireNonNull(plist, "Icon not found: " + path + ".plist"));
    } catch (Exception e) {
      throw new IllegalStateException("Could not load icon: " + path, e);
    }

    Element primary = null;
    Element secondary = null;
    Element dome = null;
    Element extra = null;
    for (Map.Entry<String, Element> frame : frames.entrySet()) {
      String name = frame.getKey();
      if (name.endsWith("_2_001.png"))
        secondary = frame.getValue();
      else if (name.endsWith("_3_001.png"))
        dome = frame.getValue();
      else if (name.endsWith("_extra_001.png"))
        extra = frame.getValue();
      else if (!name.endsWith("_glow_001.png"))
        primary = frame.getValue();
    }
    Objects.requireNonNull(primary, "Icon has no main part: " + path);

    // drawn from back to front
    layers.clear();
    addLayer(sheet, dome, Color.WHITE);
    addLayer(sheet, secondary, secondaryColor);
    Layer main = addLayer(sheet, primary, primaryColor);
    addLayer(sheet, extra, Color.WHITE);
    baseWidth = main.image.getWidth();
  }

  /** Cuts one part out of the sprite sheet and colors it. */
  private Layer addLayer(Image sheet, Element frame, Color tint) {
    if (frame == null)
      return null;

    Map<String, Node> values = readDict(frame);
    double[] rect = numbers(values.get("textureRect"));
    double[] offset = numbers(values.get("spriteOffset"));
    boolean rotated = values.get("textureRotated").getNodeName().equals("true");
    int left = (int) rect[0];
    int top = (int) rect[1];
    int width = (int) rect[2];
    int height = (int) rect[3];

    PixelReader reader = sheet.getPixelReader();
    WritableImage image = new WritableImage(width, height);
    PixelWriter writer = image.getPixelWriter();
    for (int y = 0; y < height; y++) {
      for (int x = 0; x < width; x++) {
        // rotated parts are stored turned 90 degrees clockwise
        Color pixel = rotated
            ? reader.getColor(left + height - 1 - y, top + x)
            : reader.getColor(left + x, top + y);
        writer.setColor(x, y, new Color(
            pixel.getRed() * tint.getRed(),
            pixel.getGreen() * tint.getGreen(),
            pixel.getBlue() * tint.getBlue(),
            pixel.getOpacity()));
      }
    }

    Layer layer = new Layer(image, offset[0], offset[1]);
    layers.add(layer);
    return layer;
  }

  private static Map<String, Element> readFrames(InputStream plist) throws Exception {
    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
    // do not download the DTD from apple.com
    factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
    Element root = factory.newDocumentBuilder().parse(plist).getDocumentElement();

    Element rootDict = (Element) root.getElementsByTagName("dict").item(0);
    Map<String, Element> frames = new HashMap<>();
    readDict((Element) readDict(rootDict).get("frames"))
        .forEach((name, value) -> frames.put(name, (Element) value));
    return frames;
  }

  /** A plist dict is a list of key, value, key, value... */
  private static Map<String, Node> readDict(Element dict) {
    Map<String, Node> values = new HashMap<>();
    String key = null;
    for (Node node = dict.getFirstChild(); node != null; node = node.getNextSibling()) {
      if (!(node instanceof Element))
        continue;
      if (node.getNodeName().equals("key"))
        key = node.getTextContent();
      else
        values.put(key, node);
    }
    return values;
  }

  /** Turns text like {{71,2},{61,60}} into numbers. */
  private static double[] numbers(Node node) {
    String[] parts = node.getTextContent().replaceAll("[{}]", "").split(",");
    double[] result = new double[parts.length];
    for (int i = 0; i < parts.length; i++)
      result[i] = Double.parseDouble(parts[i].trim());
    return result;
  }

  private record Layer(Image image, double offsetX, double offsetY) {
  }
}
