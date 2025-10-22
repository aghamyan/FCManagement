package database;

import model.Match;
import model.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO {

    public static void deleteFriendlyMatch(Match match){
        String sql = "DELETE FROM friendly_match WHERE home_player = ? AND away_player = ? AND home_goals = ? AND away_goals = ?";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1,match.getHomePlayer().getName());
            stmt.setString(2,match.getAwayPlayer().getName());
            stmt.setInt(3,match.getHomeGoals());
            stmt.setInt(4,match.getAwayGoals());

            stmt.executeUpdate();
            System.out.println("Match deleted from DB");
        } catch (SQLException e){
            System.out.println("Failed to delete Match"+ e.getMessage());
        }
    }

    public static void updatePlayer(Player player) {
        String sql = "UPDATE players SET wins = ?, draws = ?, losses = ?, goals_scored = ?, goals_conceded = ? WHERE name = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, player.getWins());
            stmt.setInt(2, player.getDraws());
            stmt.setInt(3, player.getLosses());
            stmt.setInt(4, player.getGoalsScored());
            stmt.setInt(5, player.getGoalsConceded());
            stmt.setString(6, player.getName());

            stmt.executeUpdate();
            System.out.println("✅ Player stats updated for: " + player.getName());

        } catch (SQLException e) {
            System.out.println("❌ Failed to update player stats: " + e.getMessage());
        }
    }
    public static void deleteAllFriendlyMatches() {
        String sql = "DELETE FROM friendly_match";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.executeUpdate();
            System.out.println("✅ All matches deleted from DB.");
        } catch (SQLException e) {
            System.out.println("❌ Failed to delete all matches: " + e.getMessage());
        }
    }
    public static void deletePlayer(Player player){
        String sql = "DELETE FROM players WHERE name = ? AND team = ?";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, player.getName());
            stmt.setString(2, player.getTeam());
            stmt.executeUpdate();
            System.out.println("Played Deleted from DB");
        }
        catch (SQLException e){
            System.out.println("Failed to Delete Player"+ e.getMessage());
        }

    }
    public static List<Match> getAllFriendlyMatchesFromDB(){
        List<Match> matches = new ArrayList<>();
        String sql = "SELECT * FROM friendly_match";

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery()){

            while (rs.next()){
                String homeName = rs.getString("home_player");
                String awayName = rs.getString("away_player");
                int homeGoals = rs.getInt("home_goals");
                int awayGoals = rs.getInt("away_goals");

                Player home = new Player(homeName,"");
                Player away = new Player(awayName,"");

                Match match = new Match(home,away);
                match.setResult(homeGoals,awayGoals);
                matches.add(match);

            }

        } catch (SQLException e)
        {
            System.out.println("Failed to load Friendly Matches:" + e.getMessage());
        }
        return matches;

    }

    public static List<Player> getAllPlayersFromDB() {
        List<Player> players = new ArrayList<>();

        String sql = "SELECT * FROM players";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Player p = new Player(
                        rs.getString("name"),
                        rs.getString("team")
                );
                p.setWins(rs.getInt("wins"));
                p.setDraws(rs.getInt("draws"));
                p.setLosses(rs.getInt("losses"));
                p.setGoalsScored(rs.getInt("goals_scored"));
                p.setGoalsConceded(rs.getInt("goals_conceded"));

                players.add(p);
            }

        } catch (SQLException e) {
            System.out.println("❌ Failed to load players: " + e.getMessage());
        }

        return players;
    }

    public static void saveFriendlyMatch(Match match) {
        String sql = "INSERT INTO friendly_match (home_player, away_player, home_goals, away_goals) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, match.getHomePlayer().getName());
            stmt.setString(2, match.getAwayPlayer().getName());
            stmt.setInt(3, match.getHomeGoals());
            stmt.setInt(4, match.getAwayGoals());

            stmt.executeUpdate();
            System.out.println("✅ Match saved!");
        } catch (SQLException e) {
            System.out.println("❌ Failed to save match: " + e.getMessage());
        }
    }

    public static void savePlayer(Player player) {
        String sql = "INSERT INTO players (name, team, wins, draws, losses, goals_scored, goals_conceded) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, player.getName());
            stmt.setString(2, player.getTeam());
            stmt.setInt(3, player.getWins());
            stmt.setInt(4, player.getDraws());
            stmt.setInt(5, player.getLosses());
            stmt.setInt(6, player.getGoalsScored());
            stmt.setInt(7, player.getGoalsConceded());

            stmt.executeUpdate();
            System.out.println("✅ Player saved to DB!");

        } catch (SQLException e) {
            System.out.println("❌ Failed to save player: " + e.getMessage());
        }
    }
}