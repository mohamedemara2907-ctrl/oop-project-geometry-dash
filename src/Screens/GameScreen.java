package Screens;

import Elements.Background;
import Elements.PlayerIcon;
import Elements.Track;
import Game.Game;
import Vehicles.CubeMode;
import java.awt.geom.Point2D;
import javafx.animation.AnimationTimer;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameScreen {
    // CubeMode physics is slow and in its own units, these fit it to the screen
    private static final double PHYSICS_SPEED = 7.0;
    private static final double UNIT_PER_CUBE = 0.19;

    private Stage stage;
    private StackPane pane;
    private Canvas canvas;
    private GraphicsContext gc;
    private Background background;
    private Track track;
    private PlayerIcon playerIcon;
    private CubeMode cube;
    private double cubeY; // distance from the floor, negative is up
    private boolean spaceHeld;
    private boolean mouseHeld;

    public GameScreen(Stage stage) {
        this.stage = stage;
        this.pane = new StackPane();
        this.canvas = new Canvas();
        this.gc = canvas.getGraphicsContext2D();
        this.background = new Background(1, Color.rgb(40, 125, 255), 60.0);
        this.track = new Track(1, Color.rgb(40, 125, 255), 600.0);
        this.playerIcon = new PlayerIcon("cube", 1, Color.LIME, Color.CYAN);
        this.cube = new CubeMode(new Point2D.Double(0, 0), null, 0);
    }

    public void start() {
        this.pane.setMinSize(0, 0);
        this.pane.getChildren().add(this.canvas);

        Scene scene = new Scene(this.pane, Game.width, Game.height);
        this.canvas.widthProperty().bind(scene.widthProperty());
        this.canvas.heightProperty().bind(scene.heightProperty());

        this.canvas.widthProperty().addListener(e -> this.drawScene());
        this.canvas.heightProperty().addListener(e -> this.drawScene());

        this.setControls(scene);
        this.stage.setScene(scene);
        this.drawScene();
        this.startAnimation();
    }

    private void setControls(Scene scene) {
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.SPACE)
                spaceHeld = true;
        });
        scene.setOnKeyReleased(e -> {
            if (e.getCode() == KeyCode.SPACE)
                spaceHeld = false;
        });
        scene.setOnMousePressed(e -> {
            if (e.getButton() == MouseButton.PRIMARY)
                mouseHeld = true;
        });
        scene.setOnMouseReleased(e -> {
            if (e.getButton() == MouseButton.PRIMARY)
                mouseHeld = false;
        });
    }

    private void updatePlayer(double dt) {
        double physicsDt = dt * PHYSICS_SPEED;
        cube.handleVelocity(physicsDt, spaceHeld || mouseHeld);

        if (!cube.isOnGround()) {
            cubeY += cube.getVelocity().getY() * physicsDt;
            if (cubeY >= 0) {
                cubeY = 0;
                cube.land();
            }
        }
        cube.handleRotationAngle(dt);
    }

    private void startAnimation() {
        AnimationTimer timer = new AnimationTimer() {
            private long lastTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime != 0) {
                    // cap dt so a lag spike does not throw the cube around
                    double dt = Math.min((now - lastTime) / 1_000_000_000.0, 0.05);
                    background.update(dt);
                    track.update(dt);
                    updatePlayer(dt);
                    drawScene();
                }
                lastTime = now;
            }
        };
        timer.start();
    }

    private void drawScene() {
        this.background.render(gc, canvas.getWidth(), canvas.getHeight());
        this.track.render(gc, canvas.getWidth(), canvas.getHeight());
        this.drawPlayer();
    }

    private void drawPlayer() {
        double size = canvas.getHeight() * 0.09;
        double x = canvas.getWidth() * 0.25;
        double y = track.getTopY(canvas.getHeight()) - size / 2 + cubeY * size * UNIT_PER_CUBE;
        this.playerIcon.render(gc, x, y, size, cube.getRotationAngle());
    }
}
