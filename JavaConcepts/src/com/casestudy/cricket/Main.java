
package com.casestudy.cricket;

import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args){

        LeagueRepo repo = new LeagueRepo();
        List<Team> tList = repo.getAllTeams();
        List<Player> pList = repo.getAllPlayers();
        LeagueDao dao = new LeagueDaoImpl(); //creatting objects

        Map<Long, List<Player>> playerMap=dao.groupPlayersByTeam(tList, pList);

        System.out.println("Players in team wise order:");
        for (Long id : playerMap.keySet()){
            System.out.println("Team ID: " + id);
            System.out.println(playerMap.get(id));
        }

        Map<String, Integer> totals =dao.totalRunsByTeam(tList, pList);
        System.out.println("Total runs by team");

        for (String team : totals.keySet()){
            System.out.println(team + " : " + totals.get(team));
        }
        Player topScorer = dao.getTopScorer(pList);

        System.out.println("Top scorer");
        System.out.println(topScorer);
        String winningTeam = dao.getWinningTeam(totals);
        System.out.println("Winning team:");
        System.out.println(winningTeam);
        System.out.println("Teams with no players:");

        for (Team team : tList){
            if (playerMap.get(team.getId()).isEmpty()){
                System.out.println(team.getName());
            }
        }
        System.out.println("Top scorer of each team:");
        for (Team team : tList){
            List<Player> players =dao.getPlayersByTeam(pList, team.getId());
            if (!players.isEmpty()) {
                Player top = dao.getTopScorer(players);
                System.out.println(team.getName()+":"+top.getName()+"-"+top.getRuns());
            }
        }
    }
}
