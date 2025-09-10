package ConnectionInterface;

public class connection {
    public String getUrl() {
        String url = "jdbc:postgresql://localhost:5432/library_db";
        return url;
    }
    public String getusername() {
        String username = "postgres";
        return username;
    }
    public String getpassword() {
        String password = "1111";
        return password;
    }


}
