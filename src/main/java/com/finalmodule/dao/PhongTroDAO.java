package com.finalmodule.dao;

import com.finalmodule.model.PhongTro;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class PhongTroDAO {

    public List<PhongTro> search(String keyword) throws SQLException {
        String sql = "SELECT p.*, h.ten_hinh_thuc FROM phong_tro p " +
                "JOIN hinh_thuc_thanh_toan h ON p.hinh_thuc_id=h.id " +
                "WHERE p.id LIKE ? OR p.ten_nguoi_thue LIKE ? OR p.so_dien_thoai LIKE ?";
        List<PhongTro> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String kw = "%" + keyword + "%";
            ps.setString(1, kw); ps.setString(2, kw); ps.setString(3, kw);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PhongTro p = new PhongTro();
                p.setId(rs.getInt("id"));
                p.setTenNguoiThue(rs.getString("ten_nguoi_thue"));
                p.setSoDienThoai(rs.getString("so_dien_thoai"));
                p.setNgayBatDau(rs.getDate("ngay_bat_dau").toLocalDate());
                p.setHinhThucId(rs.getInt("hinh_thuc_id"));
                p.setTenHinhThuc(rs.getString("ten_hinh_thuc"));
                p.setGhiChu(rs.getString("ghi_chu"));
                list.add(p);
            }
        }
        return list;
    }

    public void insert(PhongTro p) throws SQLException {
        String sql = "INSERT INTO phong_tro(ten_nguoi_thue, so_dien_thoai, ngay_bat_dau, hinh_thuc_id, ghi_chu) VALUES(?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getTenNguoiThue());
            ps.setString(2, p.getSoDienThoai());
            ps.setDate(3, Date.valueOf(p.getNgayBatDau()));
            ps.setInt(4, p.getHinhThucId());
            ps.setString(5, p.getGhiChu());
            ps.executeUpdate();
        }
    }

    public void deleteByIds(String[] ids) throws SQLException {
        String sql = "DELETE FROM phong_tro WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (String id : ids) {
                ps.setInt(1, Integer.parseInt(id));
                ps.executeUpdate();
            }
        }
    }
}

