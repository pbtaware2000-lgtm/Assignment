package com.super_x.Model;

public class Player {
    String name;
    int jersyNo;
    String team;

    public Player(String name, int jersyNo, String team){
        this.name = name;
        this.jersyNo = jersyNo;
        this.team = team;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getJersyNo() {
        return jersyNo;
    }

    public void setJersyNo(int jersyNo) {
        this.jersyNo = jersyNo;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }
    
    
}
