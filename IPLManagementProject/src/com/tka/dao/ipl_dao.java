package com.tka.dao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.tka.entity.ipl;
public class ipl_dao {

	    String path = "com.mysql.cj.jdbc.Driver";
	    String url = "jdbc:mysql://localhost:3306/ipl"; 
	    String uname = "root";
	    String pwd = "cdaf3f0848";  

	    //  Get all players
	    public List<ipl> getAllPlayers() {
	        System.out.println("Inside DAO - getAllPlayers");
	        String query = "SELECT * FROM players";
	        return fetchPlayers(query);
	    }

	    //  Filter by team_id
	    public List<ipl> getPlayersByTeam(int teamId) {
	        System.out.println("Inside DAO - getPlayersByTeam");
	        String query = "SELECT * FROM players WHERE team_id=" + teamId;
	        return fetchPlayers(query);
	    }

	    //  Filter by role
	    public List<ipl> getPlayersByRole(String role) {
	        System.out.println("Inside DAO - getPlayersByRole");
	        String query = "SELECT * FROM players WHERE role='" + role + "'";
	        return fetchPlayers(query);
	    }

	    //  Filter by player name
	    public List<ipl> searchPlayersByName(String name) {
	        System.out.println("Inside DAO - searchPlayersByName");
	        String query = "SELECT * FROM players WHERE player_name LIKE '%" + name + "%'";
	        return fetchPlayers(query);
	    }

	    //  Highest run scorer
	    public ipl getHighestRunScorer() {
	        System.out.println("Inside DAO - getHighestRunScorer");
	        String query = "SELECT * FROM players ORDER BY runs DESC LIMIT 1";
	        List<ipl> list = fetchPlayers(query);
	        return list.isEmpty() ? null : list.get(0);
	    }

	    //  Best bowler (highest wickets)
	    public ipl getBestBowler() {
	        System.out.println("Inside DAO - getBestBowler");
	        String query = "SELECT * FROM players WHERE role='Bowler' ORDER BY wickets DESC LIMIT 1";
	        List<ipl> list = fetchPlayers(query);
	        return list.isEmpty() ? null : list.get(0);
	    }

	    //  Best batsman (highest runs)
	    public ipl getBestBatsman() {
	        System.out.println("Inside DAO - getBestBatsman");
	        String query = "SELECT * FROM players WHERE role='Batsman' ORDER BY runs DESC LIMIT 1";
	        List<ipl> list = fetchPlayers(query);
	        return list.isEmpty() ? null : list.get(0);
	    }

	    //  Team wise top wicket taker
	    public ipl getBestBowlerByTeam(int teamId) {
	        System.out.println("Inside DAO - getBestBowlerByTeam");
	        String query = "SELECT * FROM players WHERE team_id=" + teamId + " ORDER BY wickets DESC LIMIT 1";
	        List<ipl> list = fetchPlayers(query);
	        return list.isEmpty() ? null : list.get(0);
	    }

	    // Common function to fetch from DB
	    private List<ipl> fetchPlayers(String query) {
	        List<ipl> playersList = new ArrayList<>();
	        try {
	            Class.forName(path);
	            try (Connection conn = DriverManager.getConnection(url, uname, pwd);
	                 Statement st = conn.createStatement();
	                 ResultSet rs = st.executeQuery(query)) {

	                while (rs.next()) {
	                    int player_id = rs.getInt("player_id");
	                    String player_name = rs.getString("player_name");
	                    String role = rs.getString("role");
	                    int team_id = rs.getInt("team_id");
	                    int runs = rs.getInt("runs");
	                    int wickets = rs.getInt("wickets");

	                    playersList.add(new ipl(player_id, player_name, role, team_id, runs, wickets));
	                }
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return playersList;
	    }
	}


