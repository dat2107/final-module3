package com.finalmodule.controller;

import com.finalmodule.dao.HinhThucDAO;
import com.finalmodule.dao.PhongTroDAO;
import com.finalmodule.model.PhongTro;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;

@WebServlet("/add")
public class AddPhongTroServlet extends HttpServlet {
    private PhongTroDAO phongTroDAO = new PhongTroDAO();
    private HinhThucDAO hinhThucDAO = new HinhThucDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("listHT", hinhThucDAO.findAll());
            req.getRequestDispatcher("/views/phongtro/add.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            String ten = req.getParameter("tenNguoiThue");
            String sdt = req.getParameter("soDienThoai");
            LocalDate ngay = LocalDate.parse(req.getParameter("ngayBatDau"));
            int hinhThucId = Integer.parseInt(req.getParameter("hinhThucId"));
            String ghiChu = req.getParameter("ghiChu");

            if (!ten.matches("^[A-Za-zÀ-ỹ\\s]{5,50}$")) {
                req.setAttribute("error", "Tên người thuê không hợp lệ!");
                doGet(req, resp);
                return;
            }
            if (!sdt.matches("\\d{10}")) {
                req.setAttribute("error", "Số điện thoại phải gồm 10 chữ số!");
                doGet(req, resp);
                return;
            }
            if (ngay.isBefore(LocalDate.now())) {
                req.setAttribute("error", "Không được chọn ngày quá khứ!");
                doGet(req, resp);
                return;
            }

            PhongTro p = new PhongTro();
            p.setTenNguoiThue(ten);
            p.setSoDienThoai(sdt);
            p.setNgayBatDau(ngay);
            p.setHinhThucId(hinhThucId);
            p.setGhiChu(ghiChu);

            phongTroDAO.insert(p);
            resp.sendRedirect("list");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
