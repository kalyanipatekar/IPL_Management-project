package com.tka.entity;

	
	public class ipl {
	    private int player_id;
	    private String player_name;
	    private String role;
	    private int team_id;
	    private int runs;
	    private int wickets;

	    public ipl(int player_id, String player_name, String role, int team_id, int runs, int wickets) {
	        this.player_id = player_id;
	        this.player_name = player_name;
	        this.role = role;
	        this.team_id = team_id;
	        this.runs = runs;
	        this.wickets = wickets;
	    }

	    public int getPlayer_id() { return player_id; }
	    public String getPlayer_name() { return player_name; }
	    public String getRole() { return role; }
	    public int getTeam_id() { return team_id; }
	    public int getRuns() { return runs; }
	    public int getWickets() { return wickets; }

	    @Override
	    public String toString() {
	        return "IPL Player [player_id=" + player_id +
	               ", player_name=" + player_name +
	               ", role=" + role +
	               ", team_id=" + team_id +
	               ", runs=" + runs +
	               ", wickets=" + wickets + "]";
	    }
	}


