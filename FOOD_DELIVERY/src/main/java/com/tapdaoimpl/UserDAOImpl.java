package com.tapdaoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    private static final String INSERT_USER =
            "INSERT INTO user (userid, username, password, email, address, phonenumber, role, lastlogindate, createddate) VALUES (?,?,?,?,?,?,?,?,?)";

    private static final String GET_USER_BY_ID =
            "SELECT * FROM user WHERE userid=?";

    private static final String GET_USER_BY_USERNAME_PASSWORD =
            "SELECT * FROM user WHERE username=? AND password=?";

    private static final String UPDATE_USER_BY_ID =
            "UPDATE user SET username=?, password=?, email=?, address=?, phonenumber=? WHERE userId=?";

    private static final String DELETE_USER_BY_ID =
            "DELETE FROM user WHERE userId=?";

    private static final String GET_ALL_USER =
            "SELECT * FROM user";

    // 🔹 LOGIN METHOD (NEW IMPORTANT METHOD)
    public User getUserByUsernameAndPassword(String username, String password) {

        User user = null;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(GET_USER_BY_USERNAME_PASSWORD)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet res = stmt.executeQuery();

            if (res.next()) {

                user = new User(
                        res.getInt("userId"),
                        res.getString("userName"),
                        res.getString("password"),
                        res.getString("email"),
                        res.getString("address"),
                        res.getString("phoneNumber"),
                        res.getString("role"),
                        res.getTimestamp("lastLoginDate"),
                        res.getTimestamp("createdDate")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    @Override
    public int addUser(User user) {
        int res = 0;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement pstm = connection.prepareStatement(INSERT_USER)) {

            pstm.setInt(1, user.getUserId());
            pstm.setString(2, user.getUserName());
            pstm.setString(3, user.getPassword());
            pstm.setString(4, user.getEmail());
            pstm.setString(5, user.getAddress());
            pstm.setString(6, user.getPhoneNumber());
            pstm.setString(7, user.getRole());
            pstm.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
            pstm.setTimestamp(9, new Timestamp(System.currentTimeMillis()));

            res = pstm.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return res;
    }

    @Override
    public User getUser(int userId) {

        User user = null;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(GET_USER_BY_ID)) {

            stmt.setInt(1, userId);
            ResultSet res = stmt.executeQuery();

            if (res.next()) {
                user = new User(
                        res.getInt("userId"),
                        res.getString("userName"),
                        res.getString("password"),
                        res.getString("email"),
                        res.getString("address"),
                        res.getString("phoneNumber"),
                        res.getString("role"),
                        res.getTimestamp("lastLoginDate"),
                        res.getTimestamp("createdDate")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }

    @Override
    public void updateUser(User user) {

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(UPDATE_USER_BY_ID)) {

            stmt.setString(1, user.getUserName());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getEmail());
            stmt.setString(4, user.getAddress());
            stmt.setString(5, user.getPhoneNumber());
            stmt.setInt(6, user.getUserId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int deleteUser(int userId) {

        int res = 0;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(DELETE_USER_BY_ID)) {

            stmt.setInt(1, userId);
            res = stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return res;
    }

    @Override
    public List<User> getAllUser() {

        List<User> list = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement stmt = connection.prepareStatement(GET_ALL_USER)) {

            ResultSet res = stmt.executeQuery();

            while (res.next()) {

                User user = new User(
                        res.getInt("userId"),
                        res.getString("userName"),
                        res.getString("password"),
                        res.getString("email"),
                        res.getString("address"),
                        res.getString("phoneNumber"),
                        res.getString("role"),
                        res.getTimestamp("lastLoginDate"),
                        res.getTimestamp("createdDate")
                );

                list.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
