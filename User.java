//User.java class
//Author: CHAN HUAN YEE (103615)
//Date Created : 29/5/2026
//Description: Class to manage user register matters

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class User implements UserInt{
    private String username;
    private String password;
    private String region;
    private Boolean logged_in;

    // Constructor
    User(String username, String password, String region){
        setUsername(username);
        setPass(password);
        setregion(region);
        this.logged_in = false;
    }

    @Override
    public Boolean login(String pass){
        if(this.password !=null && this.password.equals(pass)){
            this.logged_in = true;
            return true;
        }
        return false;
    }

    @Override
    public void register(String name, String pass,String region){
        this.create();
    }

    @Override
    public void logout(){
        this.setLogged(false);
    }

    @Override
    public void create(){
        try {
        FileWriter myWriter = new FileWriter("user.txt");
        myWriter.write(this.username+"|"+this.password+"|"+this.region+"|");
        myWriter.close();
        System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    @Override
    public void update(){

    }
    
    @Override 
    public void delete(){

    }

    // Getter
    public String getUsername(){
        return username;
    }

    public String getPass(){
        return password;
    }

    public Boolean getLogged_In(){
        return logged_in;
    }

    public String getregion(){
        return region;
    }

    // Setter
    public void setUsername(String name){
        username=name;
    }

    public void setPass(String pass){
        password=pass;
    }
    
    public void setLogged(Boolean logged){
        logged_in=logged;
    }

    public void setregion(String reg){
        region=reg;
    }
}
