package br.com.joaocarloslima;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/br/com/joaocarloslima/view.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Space Game");
        stage.show();

        // garante que a cena/anchorpane receba foco para teclas
        Platform.runLater(() -> root.requestFocus());
    }

    public static void main(String[] args) {
        launch();
    }
}
