public interface UserInt {
    Boolean login(String pass);
    void register(String name, String pass, String region);
    void logout();
    void create();
    void update();
}
