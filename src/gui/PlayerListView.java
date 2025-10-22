package gui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import model.Player;
import service.PlayerService;

public class PlayerListView extends VBox {

    private void updateStatsBox(VBox statsBox, Player player, PlayerService service) {
        var matches = service.getFriendlyMatches().stream()
                .filter(m -> m.getHomePlayer().equals(player) || m.getAwayPlayer().equals(player))
                .toList();

        int totalGames = matches.size();
        if (totalGames == 0) {
            statsBox.getChildren().setAll(new Label("No matches played."));
            return;
        }

        double totalGoals = 0, lostGoals = 0, winHandicap = 0, loseHandicap = 0;
        int lostCount = 0, winCount = 0;

        for (var m : matches) {
            int g = m.getHomePlayer().equals(player) ? m.getHomeGoals() : m.getAwayGoals();
            int og = m.getHomePlayer().equals(player) ? m.getAwayGoals() : m.getHomeGoals();
            totalGoals += g;

            if (g < og) {
                lostCount++;
                lostGoals += og;
                loseHandicap += (og - g);
            } else if (g > og) {
                winCount++;
                winHandicap += (g - og);
            }
        }

        double avgGoals = totalGoals / totalGames;
        double avgLostGoals = lostCount > 0 ? lostGoals / lostCount : 0;
        double avgWinHandicap = winCount > 0 ? winHandicap / winCount : 0;
        double avgLoseHandicap = lostCount > 0 ? loseHandicap / lostCount : 0;

        statsBox.getChildren().setAll(
                new Label("📊 Stats for " + player.getName()),
                new Label(String.format("• Avg Goals/Game: %.2f", avgGoals)),
                new Label(String.format("• Avg Opponent Goals (Losses): %.2f", avgLostGoals)),
                new Label(String.format("• Avg Handicap (Wins): +%.2f", avgWinHandicap)),
                new Label(String.format("• Avg Handicap (Losses): -%.2f", avgLoseHandicap))
        );
    }
    public PlayerListView(PlayerService playerService) {
        Label title = new Label("Registered Players");

        ListView<Player> playerList = new ListView<>();
        VBox statsBox = new VBox(5);
        statsBox.setPadding(new Insets(10));
        statsBox.setStyle("-fx-border-color: gray; -fx-border-radius: 5;");

        playerList.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, selected) -> {
            if (selected != null) {
                updateStatsBox(statsBox, selected, playerService);
            }
        });
        playerList.getItems().addAll(playerService.getAllPlayers());


        Button deleteBtn = new Button("Delete Selected Player");
        deleteBtn.setOnAction(e -> {
            Player selected = playerList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirm Deletion");
                alert.setHeaderText("Delete Player?");
                alert.setContentText("Are you sure you want to delete " + selected.getName() + "," + selected.getTeam() + "?");

                alert.showAndWait().ifPresent(response -> {
                    if (response == ButtonType.OK) {
                        playerService.removePlayer(selected);
                        playerList.getItems().setAll(playerService.getAllPlayers());
                    }
                });
            }
        });

        Button h2hBtn = new Button("H2H");
        h2hBtn.setOnAction(e -> {
            Player selected = playerList.getSelectionModel().getSelectedItem();
            if (selected != null) {
                H2HView.show(selected, playerService);
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Please select a player first.");
                alert.show();
            }
        });

        setSpacing(10);
        setPadding(new Insets(20));
        getChildren().addAll(title, playerList, deleteBtn, h2hBtn,statsBox);
    }
}