package service;

import database.PlayerDAO;
import model.Match;
import model.Player;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;

public class PlayerService {
    private List<Match> friendlyMatches = new ArrayList<>();
    private List<Player> players = new ArrayList<>();

    // Constructor for non-DB usage (legacy support)
    public PlayerService() {
        players.addAll(PlayerDAO.getAllPlayersFromDB());
        friendlyMatches.addAll(PlayerDAO.getAllFriendlyMatchesFromDB());
    }


    public void addPlayer(String name, String team) {
        players.add(new Player(name, team));
    }

    public void addFriendlyMatch(Match match) {
        friendlyMatches.add(match);
    }

    public List<Match> getFriendlyMatches() {
        return friendlyMatches;
    }



    public void removeFriendlyMatch(Match match) {
        friendlyMatches.remove(match);
    }

    public List<Player> getAllPlayers() {
        return players;
    }

    public Player findPlayerByName(String name) {
        for (Player player : players) {
            if (player.getName().equalsIgnoreCase(name)) {
                return player;
            }
        }
        return null;
    }

    public void deleteAllFriendlyMatches() {
        PlayerDAO.deleteAllFriendlyMatches();
        friendlyMatches.clear();
    }

    public void removePlayer(Player player) {
        PlayerDAO.deletePlayer(player);
        players.remove(player);
        System.out.println("Player  removed!");
    }

    public void deleteFriendlyMatchAndRevertStats(Match match) {
        Player home = findPlayerByName(match.getHomePlayer().getName());
        Player away = findPlayerByName(match.getAwayPlayer().getName());

        if (home != null && away != null) {
            // Revert goals
            home.setGoalsScored(home.getGoalsScored() - match.getHomeGoals());
            home.setGoalsConceded(home.getGoalsConceded() - match.getAwayGoals());

            away.setGoalsScored(away.getGoalsScored() - match.getAwayGoals());
            away.setGoalsConceded(away.getGoalsConceded() - match.getHomeGoals());

            // Revert result
            if (match.getHomeGoals() > match.getAwayGoals()) {
                home.setWins(home.getWins() - 1);
                away.setLosses(away.getLosses() - 1);
            } else if (match.getHomeGoals() < match.getAwayGoals()) {
                away.setWins(away.getWins() - 1);
                home.setLosses(home.getLosses() - 1);
            } else {
                home.setDraws(home.getDraws() - 1);
                away.setDraws(away.getDraws() - 1);
            }

            // Update DB
            PlayerDAO.updatePlayer(home);
            PlayerDAO.updatePlayer(away);
        }

        // Remove match from memory and DB
        friendlyMatches.remove(match);
        PlayerDAO.deleteFriendlyMatch(match);
    }
}