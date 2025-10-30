package com.finalmodule.controller;

import com.finalmodule.dao.PhongTroDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/delete")
public class DeletePhongTroServlet extends HttpServlet {
    private final PhongTroDAO phongTroDAO = new PhongTroDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/plain;charset=UTF-8");
        try {
            String[] ids = req.getParameterValues("selectedIds");

            if (ids == null || ids.length == 0) {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                resp.getWriter().write("Không có phòng trọ nào được chọn để xóa!");
                return;
            }

            phongTroDAO.deleteByIds(ids);

            // ✅ Không redirect nữa, chỉ trả text
            resp.getWriter().write("Xóa thành công");

        } catch (SQLException e) {
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            resp.getWriter().write("Lỗi khi xóa phòng trọ: " + e.getMessage());
        }
    }
}


