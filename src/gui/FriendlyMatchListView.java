package gui;

import database.PlayerDAO;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.geometry.Insets;
import model.Match;
import model.Player;
import service.PlayerService;



public class FriendlyMatchListView extends VBox {
    public FriendlyMatchListView(PlayerService playerService) {

        Label title = new Label("All Friendly Matches");

        TableView<Match> matchTable = new TableView<>();

        TableColumn<Match,String> homePlayerCol = new TableColumn<>("Home PLayer");
        homePlayerCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getHomePlayer().getName()));

        TableColumn<Match,String> awayPlayerCol = new TableColumn<>("Away Player");
        awayPlayerCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAwayPlayer().getName()));

        TableColumn<Match, Number> homeGoalsCol = new TableColumn<>("Home Goals");
        homeGoalsCol.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getHomeGoals()));

        TableColumn<Match, Number> awayGoalsCol = new TableColumn<>("Away Goals");
        awayGoalsCol.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getAwayGoals()));

        matchTable.getColumns().addAll(homePlayerCol,awayPlayerCol,homeGoalsCol,awayGoalsCol);
        matchTable.getItems().addAll(playerService.getFriendlyMatches());

        Button deleteBtn = new Button("Delete Selected Match");
        deleteBtn.setOnAction(e ->{
            Match selected = matchTable.getSelectionModel().getSelectedItem();

            if(selected != null){
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirm Deletion!!!");
                alert.setHeaderText("Delete Match?");
                alert.setContentText("Are you sure you want to delete " + selected.getHomePlayer() +"vs"+ selected.getAwayPlayer());

                alert.showAndWait().ifPresent(response -> {
                    if (response == ButtonType.OK){
                        playerService.deleteFriendlyMatchAndRevertStats(selected);
                        matchTable.getItems().clear();
                        matchTable.getItems().addAll(playerService.getFriendlyMatches());
                        PlayerDAO.deleteFriendlyMatch(selected);

                    }
                });


            }

        });

        Button deleteAllBtn = new Button("❌ Delete All Matches");
        deleteAllBtn.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Delete All");
            alert.setHeaderText("This will delete ALL friendly matches!");
            alert.setContentText("Are you sure?");

            alert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    playerService.deleteAllFriendlyMatches();
                    matchTable.getItems().clear();
                }
            });
        });

        setSpacing(10);
        setPadding(new Insets(20));
        getChildren().addAll(title,matchTable,deleteBtn,deleteAllBtn);
    }
}