package gui;

import database.PlayerDAO;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import model.Player;
import service.PlayerService;
import model.Match;
public class FriendlyMatchView extends VBox {
    public FriendlyMatchView(PlayerService playerService){
        Label title = new Label("Record Friendly Match");

        ComboBox<Player> homeBox = new ComboBox<>(FXCollections.observableArrayList(playerService.getAllPlayers()));
        ComboBox<Player> awayBox = new ComboBox<>(FXCollections.observableArrayList(playerService.getAllPlayers()));

        homeBox.setPromptText("Select Home Player");
        awayBox.setPromptText("Select Away Player");

        TextField homeGoalsField = new TextField();
        homeGoalsField.setPromptText("Home Goals");

        TextField awayGoaldField = new TextField();
        awayGoaldField.setPromptText("Away Goals");

        Button recordBtn = new Button("Record Match");
        Label resultLabel = new Label();

        recordBtn.setOnAction(e -> {
            Player home = homeBox.getValue();
            Player away = awayBox.getValue();

            try {
                int homeGoals = Integer.parseInt(homeGoalsField.getText().trim());
                int awayGoals = Integer.parseInt(awayGoaldField.getText().trim());

                if (home != null && away!=null && home != away){
                    Match match = new Match(home,away);
                    playerService.addFriendlyMatch(match);
                    match.setResult(homeGoals,awayGoals);
                    PlayerDAO.saveFriendlyMatch(match);
                    PlayerDAO.updatePlayer(match.getHomePlayer());
                    PlayerDAO.updatePlayer(match.getAwayPlayer());


                    resultLabel.setText("Match recorded: \n"+ match);

                } else{
                    resultLabel.setText("Select two Different Players.");
                }
            } catch (NumberFormatException ex){
                resultLabel.setText("Please enter valid numbers for goals.");
            }
        });

        setSpacing(10);
        setPadding(new Insets(20));
        getChildren().addAll(title,homeBox,awayBox,homeGoalsField,awayGoaldField,recordBtn,resultLabel);
    }
}
