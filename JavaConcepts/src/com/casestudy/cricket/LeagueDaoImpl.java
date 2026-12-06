package com.casestudy.cricket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LeagueDaoImpl implements LeagueDao{
    @Override
    public List<Player> getPlayersByTeam(List<Player> pList, long id){
        List<Player> res=new ArrayList<>();
        for (Player player :pList) {
            if (player.getTeam().getId()==id){
                res.add(player);
            }
        }
        return res;
    }
    @Override
    public Map<Long,List<Player>> groupPlayersByTeam(List<Team> tList, List<Player> pList){
        Map<Long,List<Player>> map =new HashMap<>();
        for (Team team:tList){
            map.put(team.getId(),getPlayersByTeam(pList,team.getId()));
        }
        return map;
    }
    @Override
    public Map<String,Integer>totalRunsByTeam(List<Team> tList,List<Player> pList){
        Map<String, Integer> map =new HashMap<>();
        for (Team team :tList){
            int total = 0;
            for (Player player:pList){
                if (player.getTeam().getId() ==team.getId()){
                    total += player.getRuns();
                }
            }map.put(team.getName(),total);
        }
        return map;
    }

    @Override
    public Player getTopScorer(List<Player> pList){
        Player topScorer =pList.get(0);
        for (Player player :pList){
            if (player.getRuns() > topScorer.getRuns()){
                topScorer =player;
            }
        }
        return topScorer;
    }
    @Override
    public String getWinningTeam(Map<String,Integer> totals){
        String winningTeam =null;
        int maxRuns = 0;
        for (String team:totals.keySet()){
            if (totals.get(team) >maxRuns){
                maxRuns = totals.get(team);
                winningTeam = team;
            }
        }
        return winningTeam;
    }
}
