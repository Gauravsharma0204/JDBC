import java.sql.*;

public class JDBCDelete {

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mystd","root", "2004");
            Statement statement = con.createStatement();
            String query = "DELETE from Student where id = 1";

            int update = statement.executeUpdate(query);
            System.out.println("--------Read Data--------");
            System.out.println("Update " + update + " Rows");


        } catch (Exception e){
            e.printStackTrace();
        }
    }

}





