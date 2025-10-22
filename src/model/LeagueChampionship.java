package model;

import java.util.Collections;
import java.util.List;
public class LeagueChampionship extends Championship{
    private int cycles;
    public LeagueChampionship(String name, List<Player> participants, int cycles){
        super(name,participants);
        this.cycles=cycles;
        generateMatches();
    }
    @Override
    public void generateMatches(){
        matches.clear();
        for(int c=0;c<cycles; c++){
            for (int i=0; i<participants.size();i++){
                for (int j=i+1; j<participants.size();j++){
                    Player p1 = participants.get(i);
                    Player p2 = participants.get(j);
                    if (c%2 == 0){
                        matches.add(new Match(p1,p2));
                    }
                    else {
                        matches.add((new Match(p2,p1)));
                    }
                }
            }

        }
    }
}
