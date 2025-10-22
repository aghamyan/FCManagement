package service;
import model.Championship;
import model.LeagueChampionship;
import model.Player;

import java.util.ArrayList;
import java.util.List;

public class ChampionshipService {
    private List<Championship> championships = new ArrayList<>();
    public void createLeagueChampionship (String name, List<Player> participants,int cycles){
        Championship league = new LeagueChampionship(name,participants,cycles);
        championships.add(league);
    }

    public List<Championship> getAllChampionships(){return championships;}
    public Championship findByName(String name){
        for(Championship c: championships){
            if (c.getName().equalsIgnoreCase(name)){
                return c;
            }
        }
        return null;

    }


}
