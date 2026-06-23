package com.example.ipl;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class Collection {
    ArrayList<Player> players = new ArrayList<>();
    Map<String, Integer> countryCount = new HashMap<>();
    public Map<String,String>setting=new HashMap<>();
    //CountryWisePlayers
    Collection(){

        try(BufferedReader br=new BufferedReader(new FileReader("src/main/resources/password.txt"))){
            String Line;
            while ((Line= br.readLine())!=null){
                String[] parts=Line.split(",");
                String clubName=parts[0].trim();
                String pass=parts[1].trim();
                setting.put(clubName,pass);
            }

        } catch (Exception e) {
            System.out.println("Error password file read"+e.getMessage());
        }


        try (BufferedReader br = new BufferedReader(new FileReader("src/main/resources/players.txt"))) {
            String line;
            
            while ((line = br.readLine()) != null) { 
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");
                String name = data[0].trim();
                String country = data[1].trim();
                int age = Integer.parseInt(data[2].trim());
                double height = Double.parseDouble(data[3].trim());
                String team = data[4].trim();
                String role = data[5].trim();
                int jerseyNumber = data[6].isEmpty() ? -1 : Integer.parseInt(data[6].trim());
                int salary = Integer.parseInt(data[7].trim());

                Player p=new Player(name, country, age, height, team, role, jerseyNumber, salary);
                players.add(p);
                countryCount.put(NormalizeString(p.getCountry()),countryCount.getOrDefault(NormalizeString(p.getCountry()), 0)+1);
            }
        
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
            System.err.println("Error reading the file: " + e.getMessage());
        }
        

    }

    void sortFunction(ArrayList<Player> pList) {
        // Sort those bad boys by name, 'cause why not?
        pList.sort((p1, p2) -> {
            // A lil' compare action between names
            return p1.getName().compareTo(p2.getName());
        });
        System.out.println("Sorted the squad by names. Boom!");
    }
   
    boolean isExistThisName(String name){
        boolean ans=false;
        for (Player temp : players) {
            if (temp.getName().equalsIgnoreCase(name)) {
                ans = true;
                break;
            }
        }
        return ans;
    }

    void exit() {

        try(BufferedWriter writer=new BufferedWriter(new FileWriter("src/main/resources/players.txt"))){
         
            for(Player p: players) {
                writer.write(p.getName()+", "+p.getCountry()+", "+p.getAge()+", "+p.getHeight()+", "+
                p.getClub()+", "+p.getPosition()+", "+p.getJerseyNumber()+", "+p.getSalary()+" ");
                writer.newLine(); 
            }
        }catch (Exception e) {
           System.out.println("Can not file write because error this"+e);
        }
        
    }

    void addPlayer(Player p){
        countryCount.put(NormalizeString(p.getCountry()),countryCount.getOrDefault(NormalizeString(p.getCountry()), 0)+1);
        players.add(p);        
    }

    Player getPlayer(int idx){
        return players.get(idx);
    }




    int getSize(){
        return players.size();
    }



    int getPlayerCount(Player p){
        return countryCount.get(p.getCountry());
    }

    Map<String, Integer>CountryWisePlayers(){
        return countryCount;
    }

    boolean isExistThisClub(String club){
        boolean flag=false;
        for (Player p : players) {
            if (p.getClub().equalsIgnoreCase(club)) {
                flag = true;
                break;
            }
        }
        return flag;
    }


    public Player getMaxSalaryOfClub(String playerClub) {
        Player ans = null; // Initialize as null to handle cases with no matches

        for (Player p : players) { // Iterate through all players
            if (p.getClub().equalsIgnoreCase(playerClub)) { // Check if player is in the requested club
                if (ans == null || p.getSalary() > ans.getSalary()) { // Update if ans is null or current player is older
                    ans = p;
                }
            }
        }

        if (ans == null) {
            throw new IllegalArgumentException("No players found in the club: " + playerClub);
        }

        return ans;
    }

    public Player getMaxAgeOfClub(String playerClub) {
        Player ans = null; // Initialize as null to handle cases with no matches

        for (Player p : players) { // Iterate through all players
            if (p.getClub().equalsIgnoreCase(playerClub)) { // Check if player is in the requested club
                if (ans == null || p.getAge() > ans.getAge()) { // Update if ans is null or current player is older
                    ans = p;
                }
            }
        }

        if (ans == null) {
            throw new IllegalArgumentException("No players found in the club: " + playerClub);
        }

        return ans;
    }



    public Player getMaxHeightOfClub(String playerClub) {
        Player ans = null; // Initialize as null to handle cases with no matches

        for (Player p : players) { // Iterate through all players
            if (p.getClub().equalsIgnoreCase(playerClub)) { // Check if player is in the requested club
                if (ans == null || p.getHeight() > ans.getHeight()) { // Update if ans is null or current player is older
                    ans = p;
                }
            }
        }

        if (ans == null) {
            throw new IllegalArgumentException("No players found in the club: " + playerClub);
        }

        return ans;
    }




    long totalSalaryOfClub(String playerClub){
        long salary=0;
        for(int i=0;i<players.size();i++){
            Player p=players.get(i);
            if(p.getClub().equalsIgnoreCase(playerClub)){
                salary+=p.getSalary();
            }
        }

        salary=salary*53;
        return salary;
    }

    Player searchByName(String name){
       Player ans=null;
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                ans = p;
                break;
            }
        }
        return ans;
    }

    ArrayList<Player> searchByClubAndCountry(String country,String club){
        ArrayList<Player> temp = new ArrayList<>();
        for (Player p : players) {
            if (p.getCountry().equalsIgnoreCase(country) &&
                    (club.equalsIgnoreCase("ANY") || p.getClub().equalsIgnoreCase(club))) {
                temp.add(p);
            }
        }
        return temp;
    }

    
    ArrayList<Player> SearchByPosition(String position){
        ArrayList<Player> temp = new ArrayList<>();
        for(int i=0;i<players.size();i++){
            Player p=players.get(i);
            if(p.getPosition().equalsIgnoreCase(position)){
                temp.add(p);
            }
        }
        return temp;
    }

    
    ArrayList<Player> SearchBySalaryRange(double low,double high){
        ArrayList<Player> temp = new ArrayList<>();
        for (Player p : players) {
            if (p.getSalary() >= low && p.getSalary() <= high) {
                temp.add(p);
            }
        }
        return temp;
    }


    ArrayList<Player> SearchByClubName(String clubName){
        ArrayList<Player> temp = new ArrayList<>();
        for (Player p : players) {
            if (p.getClub().equalsIgnoreCase(clubName)) {
                temp.add(p);
            }
        }
        return temp;
    }

    void Settings(String clubName,String password){
        setting.put(clubName,password);
        try(BufferedWriter writer =new BufferedWriter(new FileWriter("src/main/resources/password.txt",true))){
            writer.write(clubName+", "+password);
            writer.newLine();
        }catch (Exception e){
            System.out.println("Error to write password file "+e.getMessage());
        }
    }


//    void deletePlayer(Player p){
//       players.remove(p);
//    }
    public String NormalizeString(String input) {
        if (input == null || input.isEmpty()) {
            return input; // Return as-is if null or empty
        }
        // Convert to lowercase, then capitalize the first letter
        String normalized = input.trim().toLowerCase();
        return normalized.substring(0, 1).toUpperCase() + normalized.substring(1);
    }

    void deletePlayer(Player p) {
        if (players.remove(p)) {
            countryCount.put(NormalizeString(p.getCountry()), countryCount.get(NormalizeString(p.getCountry())) - 1);
            if (countryCount.get(NormalizeString(p.getCountry())) == 0) {
                countryCount.remove(NormalizeString(p.getCountry()));
            }
        }
    }






}
