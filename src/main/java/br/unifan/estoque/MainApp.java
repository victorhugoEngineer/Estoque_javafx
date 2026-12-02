package br.unifan.estoque;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("/br/unifan/estoque/view/main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);

        // Aplica o arquivo CSS de estilos (cabeçalho azul e linhas alternadas)
        String css = MainApp.class.getResource("/br/unifan/estoque/view/styles.css").toExternalForm();
        scene.getStylesheets().add(css);

        stage.setTitle("Sistema de Controle de Estoque - Projeto de Extensão");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}