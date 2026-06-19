package Models.DAO;

import Models.DTO.User;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public static Connection getConnection() throws Exception {
        Connection cnn = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            String connectionString =
                    "jdbc:sqlserver://localhost:1433;"
                    + "databaseName=SampleDB;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;";

            cnn = DriverManager.getConnection(connectionString, "sa", "12345");
            return cnn;

        } catch (ClassNotFoundException ex) {
            throw ex;
        }
    }

    public User login(String userName, String password) throws Exception {
        User user = null;
        Connection cnn = null;
        PreparedStatement preStm = null;
        ResultSet rs = null;

        try {
            cnn = getConnection();

            String sql =
                    "SELECT LastName, isAdmin "
                    + "FROM Registration "
                    + "WHERE UserName=? AND Password=?";

            preStm = cnn.prepareStatement(sql);
            preStm.setString(1, userName);
            preStm.setString(2, password);

            rs = preStm.executeQuery();

            if (rs.next()) {
                String lastName = rs.getString("LastName");
                boolean isAdmin = rs.getBoolean("isAdmin");

                user = new User(userName, password, lastName, isAdmin);
            }

        } catch (Exception ex) {
            throw ex;
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (preStm != null) {
                preStm.close();
            }
            if (cnn != null) {
                cnn.close();
            }
        }

        return user;
    }

    public User getUserByUserName(String userName) throws Exception {
        User user = null;
        Connection cnn = null;
        PreparedStatement preStm = null;
        ResultSet rs = null;

        try {
            cnn = getConnection();

            String sql =
                    "SELECT Password, LastName, isAdmin "
                    + "FROM Registration "
                    + "WHERE UserName=?";

            preStm = cnn.prepareStatement(sql);
            preStm.setString(1, userName);

            rs = preStm.executeQuery();

            if (rs.next()) {
                String password = rs.getString("Password");
                String lastName = rs.getString("LastName");
                boolean isAdmin = rs.getBoolean("isAdmin");

                user = new User(userName, password, lastName, isAdmin);
            }

        } catch (Exception ex) {
            throw ex;
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (preStm != null) {
                preStm.close();
            }
            if (cnn != null) {
                cnn.close();
            }
        }

        return user;
    }

    public List<User> searchUserByLastName(String searchValue) throws Exception {
        List<User> userList = new ArrayList<>();
        Connection cnn = null;
        PreparedStatement preStm = null;
        ResultSet rs = null;

        try {
            cnn = getConnection();

            String sql =
                    "SELECT UserName, Password, LastName, isAdmin "
                    + "FROM Registration "
                    + "WHERE LastName LIKE ?";

            preStm = cnn.prepareStatement(sql);
            preStm.setString(1, "%" + searchValue + "%");

            rs = preStm.executeQuery();

            while (rs.next()) {
                String userName = rs.getString("UserName");
                String password = rs.getString("Password");
                String lastName = rs.getString("LastName");
                boolean isAdmin = rs.getBoolean("isAdmin");

                User user = new User(userName, password, lastName, isAdmin);
                userList.add(user);
            }

        } catch (Exception ex) {
            throw ex;
        } finally {
            if (rs != null) {
                rs.close();
            }
            if (preStm != null) {
                preStm.close();
            }
            if (cnn != null) {
                cnn.close();
            }
        }

        if (userList.isEmpty()) {
            return null;
        }

        return userList;
    }

    public boolean addUser(User user) throws Exception {
        Connection cnn = null;
        PreparedStatement preStm = null;

        try {
            cnn = getConnection();

            String sql =
                    "INSERT INTO Registration "
                    + "VALUES (?, ?, ?, ?)";

            preStm = cnn.prepareStatement(sql);
            preStm.setString(1, user.getUserName());
            preStm.setString(2, user.getPassword());
            preStm.setString(3, user.getLastName());
            preStm.setBoolean(4, user.isIsAdmin());

            return preStm.executeUpdate() > 0;

        } catch (Exception ex) {
            throw ex;
        } finally {
            if (preStm != null) {
                preStm.close();
            }
            if (cnn != null) {
                cnn.close();
            }
        }
    }

    public boolean deleteUser(String userName) throws Exception {
        Connection cnn = null;
        PreparedStatement preStm = null;

        try {
            cnn = getConnection();

            String sql =
                    "DELETE Registration "
                    + "WHERE UserName=?";

            preStm = cnn.prepareStatement(sql);
            preStm.setString(1, userName);

            return preStm.executeUpdate() > 0;

        } catch (Exception ex) {
            throw ex;
        } finally {
            if (preStm != null) {
                preStm.close();
            }
            if (cnn != null) {
                cnn.close();
            }
        }
    }

    public boolean updateUser(User user) throws Exception {
        Connection cnn = null;
        PreparedStatement preStm = null;

        try {
            cnn = getConnection();

            String sql =
                    "UPDATE Registration "
                    + "SET Password=?, LastName=?, isAdmin=? "
                    + "WHERE UserName=?";

            preStm = cnn.prepareStatement(sql);
            preStm.setString(1, user.getPassword());
            preStm.setString(2, user.getLastName());
            preStm.setBoolean(3, user.isIsAdmin());
            preStm.setString(4, user.getUserName());

            return preStm.executeUpdate() > 0;

        } catch (Exception ex) {
            throw ex;
        } finally {
            if (preStm != null) {
                preStm.close();
            }
            if (cnn != null) {
                cnn.close();
            }
        }
    }
}