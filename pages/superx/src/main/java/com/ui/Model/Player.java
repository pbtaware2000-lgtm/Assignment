package com.ui.Model;

public class Player {

    int jerNo;
    String Name;
    String TeamName;

    public Player(int jerNo,String Name,String TeamName){
        this.jerNo=jerNo;
        this.Name=Name;
        this.TeamName=TeamName;
    }

    public int getJerNo() {
        return jerNo;
    }

    public void setJerNo(int jerNo) {
        this.jerNo = jerNo;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getTeamName() {
        return TeamName;
    }

    public void setTeamName(String teamName) {
        TeamName = teamName;
    }

    
}
