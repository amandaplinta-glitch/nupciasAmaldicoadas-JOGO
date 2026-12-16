package com.mycompany.maldicaonupcia;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * Classe principal da aplicacao JavaFX - A Maldicao das Nupcias.
 */
public class App extends Application {

    private static Stage primaryStage;
    private static Scene scene;
    private static Stage inventarioStage;

    private static final Locale PT_BR = new Locale("pt", "BR");

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        scene = new Scene(loadFXML("MenuPrincipal"), 980, 650);
        primaryStage.setTitle("A Maldição das Núpcias");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.setOnCloseRequest(event -> fecharInventario());
        primaryStage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        Parent root = loadFXML(fxml);
        scene.setRoot(root);
        primaryStage.sizeToScene();
    }

    public static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/fxml/" + fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Abre (ou traz para frente) o Inventario em um novo Stage separado.
     */
    public static void abrirInventario() {
        try {
            if (inventarioStage == null) {
                Parent root = loadFXML("Inventario");
                inventarioStage = new Stage();
                inventarioStage.setTitle("Inventário — A Maldição das Núpcias");
                inventarioStage.setScene(new Scene(root, 480, 650));
                inventarioStage.setResizable(false);
                if (primaryStage != null) {
                    inventarioStage.setX(primaryStage.getX() + primaryStage.getWidth() + 10);
                    inventarioStage.setY(primaryStage.getY());
                }
                inventarioStage.setOnCloseRequest(e -> inventarioStage = null);
            }
            if (!inventarioStage.isShowing()) {
                inventarioStage.show();
            }
            inventarioStage.toFront();
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir o Inventário: " + e.getMessage());
        }
    }

    public static void fecharInventario() {
        if (inventarioStage != null) {
            inventarioStage.close();
            inventarioStage = null;
        }
    }

    public static Stage getPrimaryStage() {
        return primaryStage;
    }

    public static Image carregarImagem(String caminho) {
        if (caminho == null || caminho.isEmpty()) {
            return null;
        }
        try (InputStream is = App.class.getResourceAsStream(caminho)) {
            if (is != null) {
                return new Image(is);
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar imagem: " + caminho);
        }
        return null;
    }

    public static String formatarDinheiro(double valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(PT_BR);
        return nf.format(valor);
    }

    public static void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensagem) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
