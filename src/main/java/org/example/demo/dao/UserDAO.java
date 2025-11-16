package org.example.demo.dao;

import org.example.demo.model.User;
import org.example.demo.utils.OracleConnection;
import java.sql.*;

public class UserDAO {
    
    public User findByEmail(String email) {
        String sql = "SELECT id, phonenumber, email, account_id, address_id FROM pttk_test1.TBLUSER WHERE email = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setPhoneNumber(rs.getString("phonenumber"));
                user.setEmail(rs.getString("email"));
                user.setAccountId(rs.getLong("account_id"));
                user.setAddressId(rs.getLong("address_id"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public User findById(long id) {
        String sql = "SELECT id, phonenumber, email, account_id, address_id FROM pttk_test1.TBLUSER WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setPhoneNumber(rs.getString("phonenumber"));
                user.setEmail(rs.getString("email"));
                user.setAccountId(rs.getLong("account_id"));
                user.setAddressId(rs.getLong("address_id"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public User findByAccountId(long accountId) {
        String sql = "SELECT id, phonenumber, email, account_id, address_id FROM pttk_test1.TBLUSER WHERE account_id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, accountId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setPhoneNumber(rs.getString("phonenumber"));
                user.setEmail(rs.getString("email"));
                user.setAccountId(rs.getLong("account_id"));
                user.setAddressId(rs.getLong("address_id"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public long createUser(String email, long accountId) {
        String sql_seq = "SELECT seq_user.NEXTVAL AS id FROM DUAL";
        String sql_insert = "INSERT INTO pttk_test1.TBLUSER (id, email, account_id) VALUES (?, ?, ?)";
        long newUserId = -1;

        try (Connection conn = OracleConnection.getConnection()) {

            try (PreparedStatement pstmt_seq = conn.prepareStatement(sql_seq)) {
                ResultSet rs_seq = pstmt_seq.executeQuery();
                if (rs_seq.next()) {
                    newUserId = rs_seq.getLong("id");
                }
            }

            if (newUserId == -1) {
                System.out.println("Không thể lấy ID từ sequence seq_user");
                return -1;
            }

            try (PreparedStatement pstmt_insert = conn.prepareStatement(sql_insert)) {
                pstmt_insert.setLong(1, newUserId);
                pstmt_insert.setString(2, email);
                pstmt_insert.setLong(3, accountId);

                int affectedRows = pstmt_insert.executeUpdate();

                if (affectedRows > 0) {
                    return newUserId;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public void createCustomer(long userId, String fullname) {
        String sql = "INSERT INTO pttk_test1.TBLCUSTOMER (user_id, fullname) VALUES (?, ?)";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, userId);
            pstmt.setString(2, fullname);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
