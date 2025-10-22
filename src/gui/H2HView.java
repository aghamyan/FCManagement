package gui;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Match;
import model.Player;
import service.PlayerService;

import java.util.List;

public class H2HView {
    public static void show(Player player, PlayerService playerService) {
        Stage stage = new Stage();
        stage.setTitle("H2H Matches for " + player.getName());

        VBox matchList = new VBox(10);
        matchList.setStyle("-fx-padding: 10;");

        List<Match> allMatches = playerService.getFriendlyMatches();

        for (Match match : allMatches) {
            if (match.getHomePlayer().equals(player) || match.getAwayPlayer().equals(player)) {
                String matchInfo = match.getHomePlayer().getName() + " " + match.getHomeGoals()
                        + " : " + match.getAwayGoals() + " " + match.getAwayPlayer().getName();
                matchList.getChildren().add(new Label(matchInfo));
            }
        }

        ScrollPane scrollPane = new ScrollPane(matchList);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefSize(400, 300);

        Scene scene = new Scene(scrollPane);
        stage.setScene(scene);
        stage.show();
    }
}