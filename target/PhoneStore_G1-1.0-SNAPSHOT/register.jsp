<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <title>Đăng ký tài khoản - PhoneStore</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>
        <div class="container-fluid p-5 bg-dark text-light text-center">
            <h1 class="display-4">Tạo Tài Khoản</h1>
        </div>

        <div class="container mt-5 mb-5">
            <form action="register" method="post" class="w-50 mx-auto bg-light p-4 rounded shadow">
                <div class="mb-3">
                    <label class="form-label">Tên đăng nhập</label>
                    <input type="text" class="form-control" name="user" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Mật khẩu</label>
                    <input type="password" class="form-control" name="pass" minlength="7" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Họ và tên</label>
                    <input type="text" class="form-control" name="fullname" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">số điện thoại</label>
                    <input type="text" class="form-control" name="phonenumber" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">địa chỉ</label>
                    <input type="text" class="form-control" name="address" required>
                </div>
                <button type="submit" class="btn btn-primary w-100">Đăng ký</button>
                <p class="mt-3 text-center">Đã có tài khoản? <a href="contact.jsp">Đăng nhập tại đây</a></p>
            </form>


            <%-- Hiển thị lỗi nếu có --%>
            <%
                if (session.getAttribute("register_error") != null) {
                    out.println("<div class='alert alert-danger mt-3 text-center'>" + session.getAttribute("register_error") + "</div>");
                    session.removeAttribute("register_error");
                }
            %>
        </div>

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
