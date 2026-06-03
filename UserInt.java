import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;

public interface UserInt {
    Boolean login(String pass);
    void register(String name, String pass, String region);
    void logout();
    void create();

    static User read(String user){
        try (BufferedReader br = new BufferedReader(new FileReader("user.txt"))){
            String line;
            while((line = br.readLine())!=null){
                String[] parts = line.split("\\|");
                if (parts.length>=1 && parts[0].trim().equals(user)){
                    String pass = parts.length>1?parts[1].trim() : "";
                    String region = parts.length>2?parts[2].trim() : "";
                    return new User(user,pass,region);
                } 
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        return null;
    }

    void update();
    void delete();
}
