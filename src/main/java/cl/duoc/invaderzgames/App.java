package cl.duoc.invaderzgames;

import cl.duoc.invaderzgames.model.ConsolaRetro;
import cl.duoc.invaderzgames.model.Renta;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("view/rentassecondversion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1350, 800);
        stage.setTitle("Invaderz Games - Interfaz de Vendedor");
        stage.setResizable(false); //Este es un nuevo comando encontrado en los Snippets con ayuda de Gemini, Prompt: "hacer ventana de java fx no resizable"
        stage.setScene(scene);
        stage.show();
    }
}
