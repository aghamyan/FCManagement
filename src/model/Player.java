package model;

public class Player {
    private String name;
    private String team;
    private int wins;
    private int draws;
    private int losses;
    private int goalsScored;
    private int goalsConceded;
    public Player(String name, String team){
        this.name=name;
        this.team=team;
        this.wins =0;
        this.draws=0;
        this.goalsScored=0;
        this.goalsConceded=0;
    }
    public String getName(){return name;}
    public String getTeam(){return team;}

    public int getWins(){return wins;}
    public int getDraws(){return  draws;}
    public int getLosses(){return losses;}
    public int getGoalsScored(){return goalsScored;}
    public int getGoalsConceded(){return goalsConceded;}

    public void setName(String name) {
        this.name = name;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void setDraws(int draws) {
        this.draws = draws;
    }

    public void setLosses(int losses) {
        this.losses = losses;
    }

    public void setGoalsScored(int goalsScored) {
        this.goalsScored = goalsScored;
    }

    public void setGoalsConceded(int goalsConceded) {
        this.goalsConceded = goalsConceded;
    }

    public void recordMatch(int scored, int conceded){
        goalsScored += scored;
        goalsConceded += conceded;
        if(scored>conceded){wins++;}
        else if (scored==conceded) {draws++;}
        else {losses++;}
}

@Override
public String toString() {
    return String.format(
            "%s | Team: %s | W: %d D: %d L: %d | GS: %d GC: %d",
            name, team, wins, draws, losses, goalsScored, goalsConceded
    );
}
}
