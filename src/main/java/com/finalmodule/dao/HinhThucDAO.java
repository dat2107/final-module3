package com.finalmodule.dao;

import com.finalmodule.model.HinhThucThanhToan;
import java.sql.*;
import java.util.*;

public class HinhThucDAO {
    public List<HinhThucThanhToan> findAll() throws SQLException {
        List<HinhThucThanhToan> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM hinh_thuc_thanh_toan")) {
            while (rs.next()) {
                list.add(new HinhThucThanhToan(rs.getInt("id"), rs.getString("ten_hinh_thuc")));
            }
        }
        return list;
    }
}

