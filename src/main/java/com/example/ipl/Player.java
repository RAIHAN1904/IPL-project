package com.example.ipl;
import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public class Player implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    String name;
    String country;
    int age;
    double height;
    String club;
    private final String position;
    int jerseyNumber;
    int weeklySalary;

    Player(String name,String country,int age,double height,String club,String position,int jerseyNumber,int weeklySalary){
        this.name=name; this.country=country; this.age=age; this.height=height; this.club=club;this.position=position;
        this.jerseyNumber=jerseyNumber; this.weeklySalary=weeklySalary;
    }
    
    String getName(){
        return name;
    }
    String getCountry(){
        return country;
    }
    int getAge(){
        return age;
    }
    double getHeight(){
        return height;
    }
    String getClub(){
        return club;
    }
    String getPosition(){
        return position;
    }
    int getJerseyNumber(){
        return jerseyNumber;
    }
    int getSalary(){
        return weeklySalary;
    }

   
    @Override
    public boolean equals(Object obj) {
        if(this==obj) return true;
        if(!(obj instanceof Player)) return false;
        Player p=(Player)obj;
        if(Objects.equals(p.name, this.name) && p.age==this.age && Objects.equals(p.position, this.position) && p.club==this.club &&
        p.height==this.height && Objects.equals(p.country, this.country) && p.weeklySalary==weeklySalary) return true;
        else return false;
        
    }

    @Override 
    public int hashCode() {
       
        return Objects.hash(name,country,age,height,club,position,jerseyNumber,weeklySalary);
    }

    @Override
    public String toString() {
        return "Player [name=" + name + ", country=" + country + ", age=" + age + ", height=" + height + ", club="
                + club + ", position=" + position + ", jerseyNumber=" + jerseyNumber + ", weeklySalary=" + weeklySalary
                + "]";
    }
  
}

