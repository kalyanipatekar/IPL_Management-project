package com.tka.service;

import java.util.List;
import com.tka.entity.ipl;

public class ipl_service {
	 com.tka.dao.ipl_dao dao = new com.tka.dao.ipl_dao();

	    public List<ipl> getAllPlayers() {
	        System.out.println("Inside Service - getAllPlayers");
	        return dao.getAllPlayers();
	    }

	    public List<ipl> getPlayersByTeam(int teamId) {
	        System.out.println("Inside Service - getPlayersByTeam");
	        return dao.getPlayersByTeam(teamId);
	    }

	    public List<ipl> getPlayersByRole(String role) {
	        System.out.println("Inside Service - getPlayersByRole");
	        return dao.getPlayersByRole(role);
	    }

	    public List<ipl> searchPlayersByName(String name) {
	        System.out.println("Inside Service - searchPlayersByName");
	        return dao.searchPlayersByName(name);
	    }

	    public ipl getHighestRunScorer() {
	        System.out.println("Inside Service - getHighestRunScorer");
	        return dao.getHighestRunScorer();
	    }

	    public ipl getBestBowler() {
	        System.out.println("Inside Service - getBestBowler");
	        return dao.getBestBowler();
	    }

	    public ipl getBestBatsman() {
	        System.out.println("Inside Service - getBestBatsman");
	        return dao.getBestBatsman();
	    }

	    public ipl getBestBowlerByTeam(int teamId) {
	        System.out.println("Inside Service - getBestBowlerByTeam");
	        return dao.getBestBowlerByTeam(teamId);
	    }
	}


