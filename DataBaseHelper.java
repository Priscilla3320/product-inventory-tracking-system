import java.sql.Connection;

public class DataBaseHelper {
    private static final String URL = "(DB_USER)";
    private static final String USER = "root";
    private static final String PASSWORD = "(DB_PASSWORD)";
    public static Connection getConnection() throws Exception{
        return 
        java.sql.DriverManager.getConnection(URL,USER,PASSWORD);

    }

    public static void main(String[] args)
    {
        try{
            Connection con = getConnection();
            System.out.println("connected");
            con.close();
        }
        catch(Exception e ){
            System.out.println("failed");
            e.printStackTrace();
        }
    }
    
}

