import java.sql.*;

class InsertusingPreparedStatement {

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/mystd","root", "2004");
            Statement statement = con.createStatement();
            String query = "INSERT INTO student (id, name, age) values (?,?,?) ";

            PreparedStatement prtm = con.prepareStatement(query);

            prtm.setInt(1,101);
            prtm.setString(2, "Kritika");
            prtm.setInt(3, 22);
            prtm.executeUpdate();

            prtm.setInt(1,102);
            prtm.setString(2, "Gaurav");
            prtm.setInt(3, 21);
            prtm.executeUpdate();


            System.out.println("Multiple Row Inserted : ");

        } catch (Exception e){
            e.printStackTrace();
        }
    }

}





