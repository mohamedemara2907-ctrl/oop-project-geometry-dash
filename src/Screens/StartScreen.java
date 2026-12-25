package Screens;

import java.util.Objects;

import Elements.Background;
import Elements.Track;
import Game.Game;
import javafx.animation.AnimationTimer;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class StartScreen {
    private Stage stage;
    private StackPane pane;
    private Canvas canvas;
    private GraphicsContext gc;
    private Background background;
    private Track track;
    private AnimationTimer timer;

    public StartScreen(Stage stage) {
        this.stage = stage;
        this.pane = new StackPane();
        this.canvas = new Canvas();
        this.gc = canvas.getGraphicsContext2D();
        this.background = new Background(1, Color.rgb(40, 125, 255), 60.0);
        this.track = new Track(1, Color.rgb(40, 125, 255), 60.0);
    }

    public void start() {
        this.pane.setMinSize(0, 0);
        this.pane.getChildren().addAll(this.canvas, createMenu());

        Scene scene = new Scene(this.pane, Game.width, Game.height);
        this.canvas.widthProperty().bind(scene.widthProperty());
        this.canvas.heightProperty().bind(scene.heightProperty());

        this.canvas.widthProperty().addListener(e -> this.drawScene());
        this.canvas.heightProperty().addListener(e -> this.drawScene());

        this.stage.setScene(scene);
        this.drawScene();
        this.startAnimation();
    }

    private VBox createMenu() {
        Text title = new Text("GEOMETRY DASH");
        title.setFont(Objects.requireNonNull(
                Font.loadFont(getClass().getResourceAsStream("/fonts/PUSAB.otf"), 110),
                "Title font is missing"));
        title.setFill(Color.LIMEGREEN);
        title.setStroke(Color.BLACK);
        title.setStrokeWidth(4);

        ImageView playIcon = new ImageView(new Image(Objects.requireNonNull(
                getClass().getResourceAsStream("/images/buttons/play-button.png"),
                "Play button image is missing")));
        playIcon.setFitWidth(220);
        playIcon.setPreserveRatio(true);

        Button playButton = new Button();
        playButton.setGraphic(playIcon);
        playButton.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-cursor: hand;");
        playButton.setOnAction(e -> openGameScreen());

        VBox menu = new VBox(80, title, playButton);
        menu.setAlignment(Pos.CENTER);
        return menu;
    }

    private void startAnimation() {
        this.timer = new AnimationTimer() {
            private long lastTime = 0;

            @Override
            public void handle(long now) {
                if (lastTime != 0) {
                    double dt = (now - lastTime) / 1_000_000_000.0;
                    background.update(dt);
                    track.update(dt);
                    drawScene();
                }
                lastTime = now;
            }
        };
        this.timer.start();
    }

    private void openGameScreen() {
        this.timer.stop();
        new GameScreen(this.stage).start();
    }

    private void drawScene() {
        this.background.render(gc, canvas.getWidth(), canvas.getHeight());
        this.track.render(gc, canvas.getWidth(), canvas.getHeight());
    }

}
