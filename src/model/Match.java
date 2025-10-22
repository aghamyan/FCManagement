package model;

public class Match {
    private Player homePlayer;
    private Player awayPlayer;
    private int homeGoals;
    private int awayGoals;
    private boolean isPlayed;

    public Match(Player homePlayer,Player awayPlayer){
        this.homePlayer=homePlayer;
        this.awayPlayer=awayPlayer;
        this.homeGoals=0;
        this.awayGoals=0;
        this.isPlayed=false;
    }

    public void setResult(int homeGoals,int awayGoals){
        this.homeGoals=homeGoals;
        this.awayGoals=awayGoals;
        this.isPlayed=true;

        homePlayer.recordMatch(homeGoals,awayGoals);
        awayPlayer.recordMatch(awayGoals,homeGoals);
    }

    public boolean isPlayed(){return isPlayed;}

    @Override
    public String toString(){
        if(!isPlayed){
            return  homePlayer.getName()+" vs "  + awayPlayer.getName()+ "(not played)";
        }else {
            return homePlayer.getName() + " " + homeGoals +"-" + awayGoals +" " + awayPlayer.getName();
        }

    }
    public Player getHomePlayer(){return homePlayer;}
    public Player getAwayPlayer(){return awayPlayer;}

    public int getHomeGoals() {
        return homeGoals;
    }

    public int getAwayGoals() {
        return awayGoals;
    }
}