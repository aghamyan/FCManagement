package gui;

import com.sun.tools.javac.Main;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import service.PlayerService;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.geometry.Insets;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.VBox;
import service.PlayerService;
public class MainView extends BorderPane {
    public MainView(PlayerService playerService){
        TabPane tabPane = new TabPane();

        // Player List + Stats Tab
        PlayerListView playerListView = new PlayerListView(playerService);
        ScrollPane scrollPane = new ScrollPane(playerListView);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPadding(new Insets(10));
        Tab viewTab = new Tab("View Players", scrollPane);
        viewTab.setClosable(false);

        tabPane.getTabs().add(viewTab);
        getChildren().add(tabPane);
        VBox menu = new VBox(10);
        menu.setPadding(new Insets(20));

        Button addPlayerBtn = new Button("Add Player");
        Button viewPlayersBtn = new Button("View Players");
        Button friendlyMatchBtn = new Button("Record Friendly Match");
        Button viewFriendlyMatchBtn = new Button("View Friendly Matches");


        setCenter(new PlayerListView(playerService) );

        addPlayerBtn.setOnAction(e -> setCenter(new AddPlayerView(playerService)));
        viewPlayersBtn.setOnAction(e -> setCenter(new PlayerListView(playerService)));
        friendlyMatchBtn.setOnAction(e -> setCenter(new FriendlyMatchView(playerService)));
        viewFriendlyMatchBtn.setOnAction(e -> setCenter(new FriendlyMatchListView(playerService)));
        menu.getChildren().addAll(addPlayerBtn,viewPlayersBtn,friendlyMatchBtn,viewFriendlyMatchBtn);
        setLeft(menu);
    }
}
