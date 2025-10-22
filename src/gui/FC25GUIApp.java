package gui;
import service.PlayerService;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Scanner;

public class FC25GUIApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        PlayerService playerService = new PlayerService();

        MainView mainView = new MainView(playerService);

        Scene scene = new Scene(mainView, 600,400);
        primaryStage.setTitle("FC25 Player Manager");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}