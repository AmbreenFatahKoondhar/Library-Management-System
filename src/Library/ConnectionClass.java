package Library;
import java.sql.*;
public class ConnectionClass {
    Connection con;
    Statement stm;
    ConnectionClass(){
        try {

Class.forName("com.mysql.cj.jdbc.Driver");
con=DriverManager.getConnection("jdbc:mysql://localhost:3306/practice",
        "root",
        "1228"
);

       stm=con .createStatement();
            System.out.println(" Database connected successfully!");

        }
        catch(Exception e){
            e.printStackTrace();
        }

    }
    public static void main(String[]args){
        new ConnectionClass();
    }
}
