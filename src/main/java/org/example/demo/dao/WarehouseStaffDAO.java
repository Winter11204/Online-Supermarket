package org.example.demo.dao;

import org.example.demo.utils.OracleConnection;
import java.sql.*;

public class WarehouseStaffDAO {

    public boolean isWarehouseStaff(long userId) {
        String sql = "SELECT COUNT(*) as count FROM pttk_test1.TBLWAREHOUSESTAFF WHERE STAFF_ID = ?";

        try (Connection conn = OracleConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, userId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("count") > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}