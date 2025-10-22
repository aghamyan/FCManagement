package gui;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.Player;
import service.PlayerService;

import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

public class LeaderboardView {

    public static void show(PlayerService playerService) {
        Stage leaderboardStage = new Stage();
        leaderboardStage.setTitle("🏆 Leaderboard – Top Scorers");

        VBox layout = new VBox(10);
        layout.setStyle("-fx-padding: 20;");

        Label title = new Label("⚽ Top Scorers");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        ListView<String> topScorersList = new ListView<>();

        // Count goals per player from all matches
        Map<Player, Integer> goalCounts = playerService.getFriendlyMatches().stream()
                .flatMap(m -> java.util.stream.Stream.of(
                        Map.entry(m.getHomePlayer(), m.getHomeGoals()),
                        Map.entry(m.getAwayPlayer(), m.getAwayGoals())
                ))
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                        Collectors.summingInt(Map.Entry::getValue)));

        // Sort and add to list
        goalCounts.entrySet().stream()
                .sorted(Map.Entry.<Player, Integer>comparingByValue(Comparator.reverseOrder()))
                .limit(10) // Show top 10
                .forEach(entry -> topScorersList.getItems().add(
                        entry.getKey().getName() + " (" + entry.getKey().getTeam() + ") — " + entry.getValue() + " goals"));

        layout.getChildren().addAll(title, topScorersList);
        leaderboardStage.setScene(new Scene(layout, 400, 400));
        leaderboardStage.show();
    }
}