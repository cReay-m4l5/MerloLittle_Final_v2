package ui;

/*
 * Charlotte Merlo-Little - jrlittle4
 * CIS171 Online
 * Date: 4/29/2026
 * Operating System: Windows 11
 * IDE: IntelliJ
 * Program Description(short): A virtual chess game with full chess rules and GUI interface
 * Academic Honesty: I attest that this is my original work.
 * I have not used unauthorized source code, either modified or unmodified
 * Resources used (https://www.javaspring.net/blog/chess-java-game/, https://fxdocs.github.io/docs/html5/, https://github.com/Querz/chess
 * https://docs.oracle.com/en/java/java-components/javafx/26/docs/javafx.fxml/javafx/fxml/doc-files/introduction_to_fxml.html
 * https://www.youtube.com/watch?v=X-QBP7iZICU , https://www.w3schools.com/java/java_lambda.asp , https://www.w3schools.com/java/java_hashmap.asp
 * https://docs.oracle.com/javafx/2/api/javafx/scene/doc-files/cssref.html, https://stackoverflow.com/questions/62307840/when-this-error-occurs-error1-1-java-module-javafx-reads-package-java-awt-f
 * Free Asset pack from: https://dani-maccari.itch.io/pixel-chess,
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.IOException;
import java.awt.*;

import static javafx.scene.layout.Region.USE_COMPUTED_SIZE;
import static javafx.scene.layout.Region.USE_PREF_SIZE;

public class ChessApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        try {
            final int minWindowDimension = 500;
            final int maxWindowDimensions = 815;

            FXMLLoader fxmlLoader = new FXMLLoader(ChessApplication.class.getResource("/fxml/mainView.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), USE_COMPUTED_SIZE, USE_COMPUTED_SIZE);
            stage.setTitle("Chess");
            stage.setScene(scene);
            stage.setMinHeight(minWindowDimension);
            stage.setMinWidth(minWindowDimension);
            stage.setMaxHeight(maxWindowDimensions);
            stage.setMaxWidth(maxWindowDimensions);
            stage.show();
        } catch (Throwable t) {
            t.printStackTrace();
            throw t;
        }
   }

    public static void main(String[] args) {
        launch();
    }
}
