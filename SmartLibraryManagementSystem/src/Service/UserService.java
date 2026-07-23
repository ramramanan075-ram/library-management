package Service;

import Database.DBConnection;
import java.sql.*;

public class UserService {

    public String login(String username, String password) {

        String query =
                "SELECT role FROM users WHERE username=? AND password=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                return rs.getString("role");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}