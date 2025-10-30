<%--
  Created by IntelliJ IDEA.
  User: ADMIN
  Date: 10/30/2025
  Time: 7:23 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<jsp:include page="../shared/header.jsp"/>

<h2 class="text-center mb-4">DANH SÁCH PHÒNG TRỌ</h2>

<form method="get" action="${pageContext.request.contextPath}/list" class="mb-3 d-flex">
    <input name="keyword" class="form-control me-2" placeholder="Tìm theo mã, tên hoặc SĐT">
    <button class="btn btn-primary">Tìm kiếm</button>
    <button type="button" class="btn btn-success ms-2" data-bs-toggle="modal" data-bs-target="#addModal">
        + Tạo mới
    </button>
</form>

<!-- ✅ Form ngoài chỉ để chứa bảng -->
<form id="mainForm">
    <table class="table table-striped table-hover text-center align-middle shadow-sm">
        <thead class="table-dark">
        <tr>
            <th>Chọn</th>
            <th>Mã phòng</th><th>Tên người thuê</th><th>SĐT</th>
            <th>Ngày bắt đầu</th><th>Hình thức</th><th>Ghi chú</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="p" items="${list}">
            <tr>
                <td><input type="checkbox" name="selectedIds" value="${p.id}"></td>
                <td>PT-${p.id}</td>
                <td>${p.tenNguoiThue}</td>
                <td>${p.soDienThoai}</td>
                <td>${p.ngayBatDau}</td>
                <td>${p.tenHinhThuc}</td>
                <td>${p.ghiChu}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <!-- Nút Xóa chỉ để bật modal -->
    <button type="button" class="btn btn-danger" id="btnDelete">Xóa</button>
</form>

<!-- =============== MODAL THÊM MỚI =============== -->
<div class="modal fade" id="addModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-lg modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header bg-success text-white">
                <h5 class="modal-title">Thêm thông tin thuê trọ</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                <form id="addForm" action="${pageContext.request.contextPath}/add" method="post">
                    <div class="mb-3">
                        <label class="form-label">Tên người thuê:</label>
                        <input name="tenNguoiThue" required class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Số điện thoại:</label>
                        <input name="soDienThoai" required class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Ngày bắt đầu thuê:</label>
                        <input type="date" name="ngayBatDau" required class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Hình thức thanh toán:</label>
                        <select name="hinhThucId" class="form-select">
                            <c:forEach var="h" items="${listHT}">
                                <option value="${h.id}">${h.tenHinhThuc}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Ghi chú:</label>
                        <textarea name="ghiChu" maxlength="200" class="form-control"></textarea>
                    </div>
                    <div class="text-center">
                        <button class="btn btn-success me-2">Tạo mới</button>
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<!-- =============== MODAL XÁC NHẬN XÓA =============== -->
<div class="modal fade" id="confirmDeleteModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header bg-danger text-white">
                <h5 class="modal-title">Xác nhận xóa</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                <p>Bạn có chắc chắn muốn xóa các phòng trọ đã chọn?</p>
                <form id="deleteForm" method="post" action="${pageContext.request.contextPath}/delete">
                    <!-- hidden ids will be inserted via JS -->
                    <div id="selectedIdsContainer"></div>
                    <div class="text-center mt-3">
                        <button type="submit" class="btn btn-danger me-2">Có</button>
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Không</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<div class="toast-container position-fixed top-0 end-0 p-3">
    <div id="toastMsg" class="toast align-items-center text-bg-primary border-0" role="alert" aria-live="assertive" aria-atomic="true">
        <div class="d-flex">
            <div class="toast-body" id="toastBody">
                <!-- nội dung sẽ được set qua JS -->
            </div>
            <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
        </div>
    </div>
</div>


<jsp:include page="../shared/footer.jsp"/>
