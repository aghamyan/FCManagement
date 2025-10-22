package model;
import java.util.ArrayList;
import java.util.List;
public abstract class Championship {
    protected String name;
    protected  List<Player> participants;
    protected  List<Match> matches;

    public Championship(String name, List<Player> participants){
        this.name=name;
        this.participants=participants;
        this.matches=new ArrayList<>();
    }
    public String getName(){return name;}
    public List<Player> getParticipants(){return participants;}
    public List<Match> getMatches(){return matches;}

    public abstract void generateMatches(); // subclass must implement

    public void addMatchResult(int matchindex,int homeGoals,int  awayGoals){
        if (matchindex>=0 && matchindex<matches.size()){
            Match m = matches.get(matchindex);
            if ((!m.isPlayed())){
                m.setResult(homeGoals,awayGoals);
            }
        }
    }



}
