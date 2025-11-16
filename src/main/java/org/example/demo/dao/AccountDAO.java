package org.example.demo.dao;

import org.example.demo.model.Account;
import org.example.demo.utils.OracleConnection;
import java.sql.*;

public class AccountDAO {
    
    public Account findByUsername(String username) {
        String sql = "SELECT id, username, password FROM pttk_test1.TBLACCOUNT WHERE username = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Account account = new Account();
                account.setId(rs.getLong("id"));
                account.setUsername(rs.getString("username"));
                account.setPassword(rs.getString("password"));
                return account;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Account findById(long id) {
        String sql = "SELECT id, username, password FROM pttk_test1.TBLACCOUNT WHERE id = ?";
        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Account account = new Account();
                account.setId(rs.getLong("id"));
                account.setUsername(rs.getString("username"));
                account.setPassword(rs.getString("password"));
                return account;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public long createAccount(String username, String password) {
        String sql_seq = "SELECT seq_account.NEXTVAL AS id FROM DUAL";
        String sql_insert = "INSERT INTO pttk_test1.TBLACCOUNT (id, username, password) VALUES (?, ?, ?)";
        long newAccountId = -1;

        try (Connection conn = OracleConnection.getConnection()) {

            try (PreparedStatement pstmt_seq = conn.prepareStatement(sql_seq)) {
                ResultSet rs_seq = pstmt_seq.executeQuery();
                if (rs_seq.next()) {
                    newAccountId = rs_seq.getLong("id");
                }
            }

            if (newAccountId == -1) {
                System.out.println("Không thể lấy ID từ sequence seq_account");
                return -1;
            }

            try (PreparedStatement pstmt_insert = conn.prepareStatement(sql_insert)) {
                pstmt_insert.setLong(1, newAccountId);
                pstmt_insert.setString(2, username);
                pstmt_insert.setString(3, password);

                int affectedRows = pstmt_insert.executeUpdate();

                if (affectedRows > 0) {
                    return newAccountId;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }
}
