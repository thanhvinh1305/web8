package com.example.room.servlet;

import com.example.room.dao.PaymentMethodDAO;
import com.example.room.dao.RoomRentalDAO;
import com.example.room.model.PaymentMethod;
import com.example.room.model.RoomRental;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/room-rental")
public class RoomRentalServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("search".equals(action)) {
            String keyword = request.getParameter("keyword");
            List<RoomRental> rooms = RoomRentalDAO.searchRooms(keyword);
            request.setAttribute("rooms", rooms);
        } else {
            List<RoomRental> rooms = RoomRentalDAO.getAllRooms();
            request.setAttribute("rooms", rooms);
        }

        List<PaymentMethod> payments = PaymentMethodDAO.getAll();
        request.setAttribute("payments", payments);

        request.getRequestDispatcher("/room_list.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String tenNguoiThue = request.getParameter("tenantName");
        String sdt = request.getParameter("phone");
        String startDateStr = request.getParameter("startDate");
        String hinhThucIdStr = request.getParameter("paymentMethodId");
        String ghiChu = request.getParameter("note");

        String error = null;

        if (tenNguoiThue == null || !tenNguoiThue.matches("^[\\p{L}\\s]{5,50}$"))
            error = "Tên người thuê không hợp lệ";
        else if (sdt == null || !sdt.matches("\\d{10}"))
            error = "Số điện thoại phải có 10 số";
        else if (startDateStr == null)
            error = "Ngày bắt đầu không được để trống";
        else {
            try {
                LocalDate date = LocalDate.parse(startDateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                if (date.isBefore(LocalDate.now())) error = "Ngày bắt đầu không được là quá khứ";
            } catch (Exception e) {
                error = "Ngày bắt đầu không hợp lệ";
            }
        }

        if (hinhThucIdStr == null || hinhThucIdStr.isEmpty())
            error = "Hình thức thanh toán không hợp lệ";

        if (ghiChu != null && ghiChu.length() > 200)
            error = "Ghi chú tối đa 200 ký tự";

        if (error != null) {
            request.setAttribute("errorMsg", error);
            doGet(request, response);
            return;
        }

        LocalDate ngayBatDau = LocalDate.parse(startDateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        RoomRental r = new RoomRental();
        r.setTenNguoiThue(tenNguoiThue);
        r.setSoDienThoai(sdt);
        r.setNgayBatDau(ngayBatDau);
        r.setHinhThucId(Integer.parseInt(hinhThucIdStr));
        r.setGhiChu(ghiChu);

        RoomRentalDAO.insertRoom(r);
        response.sendRedirect("room-rental");
    }
}
