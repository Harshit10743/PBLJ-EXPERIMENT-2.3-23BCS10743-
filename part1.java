import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class part1 
{
    public static void main(String args[]) 
    {
        String url = "jdbc:mysql://bytexldb.com:5051/db_43ys2pwd3";
        String user = "user_43ys2pwd3";
        String pswd = "p43ys2pwd3";
        try 
        {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Connection con = DriverManager.getConnection(url, user, pswd);
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employees");
            while (rs.next()) 
            {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }
        } 
        catch (Exception e) 
        {
            System.out.println("Connection failed");
        }
    }
}
