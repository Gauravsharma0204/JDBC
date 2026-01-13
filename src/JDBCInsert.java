import java.sql.*;

public class JDBCInsert {

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mystd","root", "2004");
            Statement statement = con.createStatement();
            String query = "INSERT INTO student (id, name, age) values (01,'Mohit', 20) ";
            String query1 = "INSERT INTO student (id, name, age) values (01,'Shyam', 20) ";

            int update = statement.executeUpdate(query);
            int update1 = statement.executeUpdate(query1);
            System.out.println("--------Read Data--------");
            System.out.println("Inserted " + update + " Rows");
            System.out.println("Inserted " + update1 + " Rows");

        } catch (Exception e){
            e.printStackTrace();
        }
    }

}





