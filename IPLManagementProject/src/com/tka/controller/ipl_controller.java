package com.tka.controller;
import java.util.List;
import com.tka.entity.ipl;
import com.tka.service.ipl_service;

public class ipl_controller {
	  public static void main(String[] args) {
	        System.out.println("Inside Controller");
	        ipl_service service = new ipl_service();

	        //  1. Get all players
	        System.out.println("\n--- All Players ---");
	        List<ipl> allPlayers = service.getAllPlayers();
	        allPlayers.forEach(System.out::println);

	        // 2. Filter by Team ID
	        System.out.println("\n--- Players in Team 1 ---");
	        List<ipl> teamPlayers = service.getPlayersByTeam(1);
	        teamPlayers.forEach(System.out::println);

	        //3. Filter by Role
	        System.out.println("\n--- Batsmen ---");
	        List<ipl> batsmen = service.getPlayersByRole("Batsman");
	        batsmen.forEach(System.out::println);

	        // 4. Search by Name
	        System.out.println("\n--- Search for 'Virat' ---");
	        List<ipl> searchResult = service.searchPlayersByName("Virat");
	        searchResult.forEach(System.out::println);

	        // 5. Highest Run Scorer
	        System.out.println("\n--- Highest Run Scorer ---");
	        System.out.println(service.getHighestRunScorer());

	        // 6. Best Bowler
	        System.out.println("\n--- Best Bowler ---");
	        System.out.println(service.getBestBowler());

	        // 7. Best Batsman
	        System.out.println("\n--- Best Batsman ---");
	        System.out.println(service.getBestBatsman());

	        // 8. Best Bowler in Team 1
	        System.out.println("\n--- Best Bowler in Team 1 ---");
	        System.out.println(service.getBestBowlerByTeam(1));
	    }
	}


