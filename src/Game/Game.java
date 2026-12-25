package Game;

import java.util.Objects;

import Screens.StartScreen;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Game extends Application {
    public static final double width = 1920;
    public static final double height = 1080;

    @Override
    public void start(Stage stage) {
        stage.setTitle("Geometry Dash");

        StartScreen startScreen = new StartScreen(stage);
        startScreen.start();

        stage.setResizable(true);
        stage.setFullScreen(true);
        stage.getIcons().add(new Image(
                Objects.requireNonNull(getClass().getResourceAsStream("/images/icon.png"), "Game Icon is missing")));

        stage.show();
    }
}
