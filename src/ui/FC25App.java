package ui;

import model.Championship;
import model.Match;
import model.Player;
import service.PlayerService;
import service.ChampionshipService;

import java.util.List;
import java.util.Scanner;

public class FC25App {
    private final PlayerService playerService = new PlayerService();
    private final ChampionshipService championshipService = new ChampionshipService();
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n--- FC25 Manager ---");
            System.out.println("1. Add Player");
            System.out.println("2. View Players");
            System.out.println("3. Create Championship");
            System.out.println("4. View Championships");
            System.out.println("5. Add Match Result");
            System.out.println("6. Show Player Stat");
            System.out.println("7. Friendly Match");
            System.out.println("0. Exit");

            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addPlayer();
                case 2 -> viewPlayers();
                case 3 ->createChampionship();
                case 4 -> viewChampionships();
                case 5 -> addMatchResult();
                case 6 -> showPlayerStats();
                case 7 -> addFriendlyMatch();
                case 0 -> {
                    System.out.println("Exiting. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void addFriendlyMatch(){
     List<Player> players = playerService.getAllPlayers();
     for (int i=0; i<players.size(); i++){
         Player player = players.get(i);
         System.out.println((i+1) + "."+player.getName());
     }
        System.out.println("Select Home Player Number");
     int homeIndex = scanner.nextInt()-1;
        System.out.println("Select Away Player Number");
        int awayIndex = scanner.nextInt()-1;
        scanner.nextLine();

        Player homePlayer = players.get(homeIndex);
        Player awayPlayer = players.get(awayIndex);

        System.out.println("Enter Goals for "+ homePlayer.getName()+ ":");
        int homeGoals = scanner.nextInt();
        System.out.println("Enter Goals for " + awayPlayer.getName()+ ":");
        int awayGoals = scanner.nextInt();
        scanner.nextLine();

        Match friendly = new Match(homePlayer,awayPlayer);
        friendly.setResult(homeGoals,awayGoals);
    }

    private void showPlayerStats(){
        var players = playerService.getAllPlayers();
        for (int i =0; i<players.size(); i++){
          Player p =players.get(i);
            System.out.printf("%-15s | W:%d D:%d L:%d | GS:%d GC:%d%n",
                    p.getName(), p.getWins(), p.getDraws(), p.getLosses(),
                    p.getGoalsScored(), p.getGoalsConceded());
        }

    }
    private void addMatchResult(){
     var allChampionships = championshipService.getAllChampionships();

     for (int i=0; i < allChampionships.size(); i++){
         var championship = allChampionships.get(i);
         System.out.println("\n" + (i + 1) + ". " + championship.getName());

     }
        System.out.println("Enter Championship number:");
        int choice = scanner.nextInt();
        scanner.nextLine();
        Championship selected = allChampionships.get(choice-1);
        List<Match> matches = selected.getMatches();
        for (int i=0; i<matches.size(); i++){
            Match m = matches.get(i);
            System.out.println((i+1) +"."+ m);
        }
        System.out.println("Enter Match Number: ");
        int matchChoice = scanner.nextInt();
        scanner.nextLine();
        Match m1= matches.get(matchChoice-1);
        if(m1.isPlayed()){
            System.out.println("Match has already a final result");
            return;
        }
        System.out.println("Enter goals for "+ m1.getHomePlayer().getName()+":");
        int homeGoals = scanner.nextInt();
        System.out.println("Enter goals for "+ m1.getAwayPlayer().getName()+":");
        int awayGoals = scanner.nextInt();
        scanner.nextLine();
        m1.setResult(homeGoals,awayGoals);
        System.out.println("Result Saved!");
    }
    private void viewChampionships() {
        var allChampionships = championshipService.getAllChampionships();
        if (allChampionships.isEmpty()) {
            System.out.println("No championships created.");
            return;
        }

        for (int i = 0; i < allChampionships.size(); i++) {
            var champ = allChampionships.get(i);
            System.out.println("\n" + (i + 1) + ". " + champ.getName());

            // Show Matches
            for (Match m : champ.getMatches()) {
                System.out.println("   " + m);
            }

            // Show Standings
            System.out.println("   --- Standings ---");
            for (Player p : champ.getParticipants()) {
                System.out.printf("   %-15s W:%d D:%d L:%d  GS:%d GC:%d%n",
                        p.getName(), p.getWins(), p.getDraws(), p.getLosses(),
                        p.getGoalsScored(), p.getGoalsConceded());
            }
        }
    }

    private void addPlayer() {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();
        System.out.print("Enter team name: ");
        String team = scanner.nextLine();
        playerService.addPlayer(name, team);
        System.out.println("Player added successfully.");
    }

    private void viewPlayers() {
        System.out.println("--- Registered Players ---");
        for (Player player : playerService.getAllPlayers()) {
            System.out.println(player);
        }
    }
    private void createChampionship(){
        System.out.println("Enter Championship name:");
        String name = scanner.nextLine();

        System.out.println("Choose type");
        System.out.println("1. League");
        int type = scanner.nextInt();
        scanner.nextLine();

        if(type==1){
            System.out.println("Enter number of cycles (1 or 2):");
            int cycles = scanner.nextInt();
            scanner.nextLine();

            var allPlayers = playerService.getAllPlayers();
            if(allPlayers.size()<2){
                System.out.println("At least 2 players needed");
                return;
            }
            championshipService.createLeagueChampionship(name, allPlayers,cycles);
            System.out.println("League championship Created!");

        } else {
            System.out.println("Ivalid type(only league supported for now!)");
    }
}}