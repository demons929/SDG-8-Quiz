// Created by Chan Huan Yee
public class User{
    private String username;
    private String password;
    private Boolean logged_in;

    // Constructor
    User(String username, String password){
        setUsername(username);
        setPass(password);
    }
    public Boolean login(String pass){
        return password==pass;
    }

    public void register(){
        
    }

    public void logout(){
        setLogged(false);
    }

    public void update(){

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
}
