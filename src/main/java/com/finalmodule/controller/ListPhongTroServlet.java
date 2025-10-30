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
import java.util.List;

@WebServlet("/list")
public class ListPhongTroServlet extends HttpServlet {
    private final PhongTroDAO phongTroDAO = new PhongTroDAO();
    private final HinhThucDAO hinhThucDAO = new HinhThucDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            String keyword = req.getParameter("keyword");
            if (keyword == null) keyword = "";
            req.setAttribute("list", phongTroDAO.search(keyword));
            req.setAttribute("listHT", hinhThucDAO.findAll());
            req.getRequestDispatcher("/views/phongtro/list.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

