<%-- 
    Document   : update
    Created on : Jul 7, 2025, 11:23:34 AM
    Author     : duynu
--%>

<%@page import="model.OrderItem"%>
<%@page import="java.util.List"%>
<%@page import="model.Customers"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    User u = (User) session.getAttribute("user");
    Customers c = (Customers) session.getAttribute("customer");
    List<OrderItem> listitem = null;
    if (session.getAttribute("listitem") != null) {
        listitem = (List<OrderItem>) session.getAttribute("listitem");
    }
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8">
        <title>PHONESTORE - Phone Website</title>
        <meta content="width=device-width, initial-scale=1.0" name="viewport">
        <meta content="Free HTML Templates" name="keywords">
        <meta content="Free HTML Templates" name="description">

        <!-- Favicon -->
        <link href="img/favicon.ico" rel="icon">

        <!-- Google Web Fonts -->
        <link rel="preconnect" href="https://fonts.googleapis.com">
        <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
        <link href="https://fonts.googleapis.com/css2?family=Emblema+One&family=Poppins:wght@400;600&display=swap"
              rel="stylesheet">

        <!-- Icon Font Stylesheet -->
        <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.0/css/all.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.4.1/font/bootstrap-icons.css" rel="stylesheet">

        <!-- Libraries Stylesheet -->
        <link href="lib/animate/animate.min.css" rel="stylesheet">
        <link href="lib/owlcarousel/assets/owl.carousel.min.css" rel="stylesheet">

        <!-- Customized Bootstrap Stylesheet -->
        <link href="css/bootstrap.min.css" rel="stylesheet">

        <!-- Template Stylesheet -->
        <link href="css/style.css" rel="stylesheet">
    </head>
    <body>

        <div class="container-fluid bg-dark px-0">
            <div class="row gx-0 wow fadeIn" data-wow-delay="0.1s">
                <div class="col-lg-3 bg-primary d-none d-lg-block">
                    <a href="index.html"
                       class="navbar-brand w-100 h-100 m-0 p-0 d-flex align-items-center justify-content-center">
                        <h1 class="m-0 display-7 text-white text-uppercase">MOBILESTORE</h1>
                    </a>
                </div>
                <div class="col-lg-9">
                    <div class="row gx-0 d-none d-lg-flex bg-dark">
                        <div class="col-6 px-5 text-start">
                            <div class="h-100 d-inline-flex align-items-center py-2 me-4">
                                <i class="fa fa-envelope text-primary me-2"></i>
                                <p class="mb-0">info@example.com</p>
                            </div>
                        </div>
                        <div class="col-6 px-5 text-end">    
                            <div class="h-100 d-inline-flex align-items-center py-2">
                                <i class="fa fa-phone-alt text-primary me-2"></i>
                                <p class="mb-0">+012 345 6789</p>
                            </div>
                        </div>
                    </div>
                    <nav class="navbar navbar-expand-lg navbar-dark p-3 p-lg-0 px-lg-5" style="background: #111111;">
                        <a href="index.html" class="navbar-brand d-block d-lg-none">
                            <h1 class="m-0 display-4 text-primary text-uppercase">Chefer</h1>
                        </a>
                        <button type="button" class="navbar-toggler" data-bs-toggle="collapse"
                                data-bs-target="#navbarCollapse">
                            <span class="navbar-toggler-icon"></span>
                        </button>


                        <% if (u == null) { %>
                        <div class="collapse navbar-collapse justify-content-between" id="navbarCollapse">
                            <div class="navbar-nav mr-auto py-0">
                                <a href="phonehome" class="nav-item nav-link">Home</a>

                                <a href="phone" class="nav-item nav-link">Phone</a>
                                <a href="review" class="nav-item nav-link">Review</a>

                            </div>
                        </div>
                        <div class="d-none d-lg-flex align-items-center py-2">

                            <a class="btn btn-outline-secondary btn-square rounded-circle ms-2" href="login">
                                <i class="fas fa-user"></i>
                            </a>
                            <a class="btn btn-outline-secondary btn-square rounded-circle ms-2" href="login">
                                <i class="bi bi-cart-fill"></i>
                            </a>
                        </div>
                        <% } else {%>
                        <div class="collapse navbar-collapse justify-content-between" id="navbarCollapse">
                            <div class="navbar-nav mr-auto py-0">
                                <a href="phonehome" class="nav-item nav-link">Home</a>

                                <a href="phone" class="nav-item nav-link">Phone</a>
                                <a href="review" class="nav-item nav-link">Review</a>

                                <% if (u.getRole() == 0) {%>
                                <div class="nav-item dropdown">
                                    <a href="#" class="nav-link dropdown-toggle" data-bs-toggle="dropdown">Pages</a>
                                    <div class="dropdown-menu rounded-0 m-0">
                                        <a href="admin?action=edit" class="dropdown-item">Edit Product</a>
                                        <a href="admin?action=create" class="dropdown-item">Create Product</a>

                                    </div>
                                </div>
                                <% }%>
                            </div>
                        </div>
                        <div class="d-none d-lg-flex align-items-center py-2">
                            <div class="nav-item dropdown">
                                <a href="#" class="nav-link dropdown-toggle" data-bs-toggle="dropdown">
                                    <i class="fas fa-user"></i>
                                </a>
                                <div class="dropdown-menu rounded-0 m-0">
                                    <a href="feature.jsp" class="dropdown-item"><%= c.getName()%></a>
                                    <a href="customers?id=<%= c.getCus_id()%>" class="dropdown-item">Edit</a>
                                    <a href="customers?action=pass&id=<%= u.getId()%>" class="dropdown-item">Password</a>
                                    <a href="payment?action=history&cid=<%= c.getCus_id()%>" class="dropdown-item">Payment History</a>
                                    <a href="logout" class="dropdown-item">Logout</a>

                                </div>
                            </div>
                            <%
                                int sumquantity = 0;
                                if (listitem != null) {
                                    for (OrderItem oi : listitem) {
                                        sumquantity = sumquantity + oi.getQuantity();
                                    }
                                }

                            %>
                            <a class="btn btn-outline-secondary btn-square rounded-circle ms-2" href="orderitem?cid=<%= c.getCus_id()%>">
                                <% if (sumquantity == 0) { %>
                                <i class="bi bi-cart-fill position-relative"></i>
                                <% } else {%>
                                <i class="bi bi-cart-fill position-relative">
                                    <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                                        <%= sumquantity%>
                                        <span class="visually-hidden">sản phẩm trong giỏ</span>
                                    </span>
                                </i>
                                <% } %>
                            </a>
                        </div>
                        <% }%>
                    </nav>
                </div>
            </div>
        </div>



        
        
        <!-- Hero Start -->
        <div class="container-fluid p-5 mb-5 bg-dark text-secondary">
            <div class="container wow fadeIn" data-wow-delay="0.1s">
                <h1 class="display-1 text-secondary text-center mb-0">Change Password</h1>
            </div>
        </div>
        <!-- Hero End -->
        <div class="container mt-5 mb-5">
            <form action="customers?action=pass&user=<%= u.getUsername()%>" method="post" class="w-50 mx-auto bg-light p-4 rounded shadow">

                <div class="mb-3">
                    <!--                    <label class="form-label"></label>-->
                    <input type="hidden" class="form-control" name="uid" value="<%= u.getId()%>" readonly>
                </div>
                 <div class="mb-3">
                    <label class="form-label">mật khẩu hiện tại</label>
                    <input type="password" class="form-control" name="currentpass" required>
                </div>

                <div class="mb-3">
                    <label class="form-label">mật khẩu mới</label>
                    <input type="password" class="form-control" name="pass_1" required minlength="8">
                </div>

                <div class="mb-3">
                    <label class="form-label">nhập lại mật khẩu mới</label>
                    <input type="password" class="form-control" name="pass_2" required minlength="8">
                </div>

                <div class="text-center mb-3">
                    <a href="phonehome" class="btn btn-primary w-25">Back</a>
                    <button type="submit" class="btn btn-primary w-25">Update</button>
                    
                </div>
            </form>


            <%-- Hiển thị lỗi nếu có --%>
            <%
                if (session.getAttribute("change_error") != null) {
                    out.println("<div class='alert alert-danger mt-3 text-center'>" + session.getAttribute("change_error") + "</div>");
                    session.removeAttribute("change_error");
                }
            %>
            <%
                if (session.getAttribute("error_pass") != null) {
                    out.println("<div class='alert alert-danger mt-3 text-center'>" + session.getAttribute("error_pass") + "</div>");
                    session.removeAttribute("error_pass");
                }
            %>
        </div>
        
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>
