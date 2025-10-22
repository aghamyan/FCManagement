package gui;


import database.PlayerDAO;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import model.Player;
import service.PlayerService;
import model.Match;
import javafx.scene.layout.VBox;

public class AddPlayerView extends VBox {



    public AddPlayerView(PlayerService playerService){
        Label title = new Label("Add Player");

        TextField name = new TextField();
        name.setPromptText("Enter Name");

        TextField team = new TextField();
        team.setPromptText("Enter Team");

        Button registerBtn = new Button("Register the Player");
        Label registerLabel = new Label();

        registerBtn.setOnAction(e -> {
        String playerName = name.getText().trim();
        String teamName = team.getText().trim();
if(!playerName.isEmpty() && !teamName.isEmpty()){
    Player player = new Player(playerName,teamName);
    playerService.addPlayer(playerName,teamName);
    PlayerDAO.savePlayer(player);
    registerLabel.setText("Player added " + playerName );
    name.clear();
    team.clear();
} else
                 registerLabel.setText("Please fill both fields.");

                });

        setSpacing(10);
        setPadding(new Insets(20));
        getChildren().addAll(title,name,team,registerBtn,registerLabel);
    }
}
