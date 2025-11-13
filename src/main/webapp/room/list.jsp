<%--
  Created by IntelliJ IDEA.
  User: nguye
  Date: 11/13/2025
  Time: 10:22 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
  <title>Quản lý thuê phòng trọ</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
  <h2>Danh sách thuê phòng trọ</h2>

  <c:if test="${not empty errorMsg}">
    <div class="alert alert-danger">${errorMsg}</div>
  </c:if>


  <form class="row mb-3" method="get" action="room-rental">
    <input type="hidden" name="action" value="search">
    <div class="col-auto">
      <input type="text" name="keyword" class="form-control" placeholder="Mã phòng, tên, số điện thoại">
    </div>
    <div class="col-auto">
      <button type="submit" class="btn btn-primary">Tìm kiếm</button>
    </div>
  </form>


  <button class="btn btn-success mb-3" onclick="document.getElementById('createForm').style.display='block'">Tạo mới</button>


  <div id="createForm" style="display:none;" class="border p-3 mb-3">
    <form method="post" action="room-rental">
      <div class="mb-2">
        <label>Tên người thuê trọ</label>
        <input type="text" name="tenantName" class="form-control" required pattern="[A-Za-z\s]{5,50}">
      </div>
      <div class="mb-2">
        <label>Số điện thoại</label>
        <input type="text" name="phone" class="form-control" required pattern="\d{10}">
      </div>
      <div class="mb-2">
        <label>Ngày bắt đầu thuê</label>
        <input type="date" name="startDate" class="form-control" required min="<%=java.time.LocalDate.now()%>">
      </div>
      <div class="mb-2">
        <label>Hình thức thanh toán</label>
        <select name="paymentMethodId" class="form-control" required>
          <c:forEach var="p" items="${payments}">
            <option value="${p.id}">${p.name}</option>
          </c:forEach>
        </select>
      </div>
      <div class="mb-2">
        <label>Ghi chú</label>
        <textarea name="note" class="form-control" maxlength="200"></textarea>
      </div>
      <button type="submit" class="btn btn-primary">Tạo mới</button>
      <button type="button" class="btn btn-secondary" onclick="document.getElementById('createForm').style.display='none'">Hủy</button>
    </form>
  </div>


  <form id="deleteForm" method="post" action="room-rental?action=delete">
    <table class="table table-bordered">
      <thead>
      <tr>
        <th><input type="checkbox" id="selectAll" onclick="selectAllCheckboxes(this)"></th>
        <th>Mã phòng</th>
        <th>Tên người thuê</th>
        <th>SĐT</th>
        <th>Ngày bắt đầu</th>
        <th>Hình thức thanh toán</th>
        <th>Ghi chú</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="r" items="${rooms}">
        <tr>
          <td><input type="checkbox" name="roomIds" value="${r.roomId}"></td>
          <td>${r.roomId}</td>
          <td>${r.tenantName}</td>
          <td>${r.phone}</td>
          <td>${r.startDate}</td>
          <td>${r.paymentMethodName}</td>
          <td>${r.note}</td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
    <button type="button" class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#deleteModal">Xóa</button>
  </form>


  <div class="modal fade" id="deleteModal" tabindex="-1">
    <div class="modal-dialog">
      <div class="modal-content">
        <div class="modal-header">
          <h5 class="modal-title">Xác nhận xóa</h5>
          <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
        </div>
        <div class="modal-body" id="modalBody"></div>
        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Hủy</button>
          <button type="button" class="btn btn-danger" onclick="submitDelete()">Xóa</button>
        </div>
      </div>
    </div>
  </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script>
  function selectAllCheckboxes(source) {
    document.querySelectorAll('input[name="roomIds"]').forEach(cb => cb.checked = source.checked);
  }

  const deleteModal = new bootstrap.Modal(document.getElementById('deleteModal'));
  document.querySelector('[data-bs-target="#deleteModal"]').addEventListener('click', function() {
    let selected = [];
    document.querySelectorAll('input[name="roomIds"]:checked').forEach(cb => selected.push(cb.value));
    if(selected.length === 0) {
      alert("Chọn ít nhất một phòng để xóa!");
      deleteModal.hide();
      return;
    }
    document.getElementById('modalBody').innerText = "Bạn có muốn xóa thông tin thuê trọ " + selected.join(', ') + " không?";
  });

  function submitDelete() {
    document.getElementById('deleteForm').submit();
  }
</script>
</body>
</html>
