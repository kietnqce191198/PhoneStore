<%-- 
    Document   : menu
    Created on : Jun 23, 2025, 9:37:57 PM
    Author     : duynu
--%>

<%@page import="java.util.ArrayList"%>
<%@page import="model.Phone"%>
<%@page import="model.Payments"%>
<%@page import="model.Orders"%>
<%@page import="model.OrderItem"%>
<%@page import="java.util.List"%>
<%@page import="model.Customers"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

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
        <!-- Spinner Start -->
        <div id="spinner" class="show bg-dark position-fixed translate-middle w-100 vh-100 top-50 start-50 d-flex align-items-center justify-content-center">
            <div class="spinner-border text-primary" role="status" style="width: 3rem; height: 3rem;"></div>
        </div>
        <!-- Spinner End -->


        <!-- Header Start -->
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
                        <% } %>
                    </nav>
                </div>
            </div>
        </div>
        <!-- Header End -->


        <!-- Hero Start -->
        <div class="container-fluid p-5 mb-5 bg-dark text-secondary">
            <div class="container wow fadeIn" data-wow-delay="0.1s">
                <h1 class="display-1 text-secondary text-center mb-0">History</h1>
            </div>
            
        </div>
        <!-- Hero End -->


        <div class="container">
            <!-- Form Start -->
            <%
                List<Orders> listorder = (List<Orders>) request.getAttribute("listorder");
                List<Phone> listphone = (List<Phone>) request.getAttribute("listphone");
                List<Payments> listpayment = null;
                if (request.getAttribute("listpayment") != null) {
                    listpayment = (List<Payments>) request.getAttribute("listpayment");
                }
                List<OrderItem> listpayitem = null;
                if (request.getAttribute("listpayitem") != null) {
                    listpayitem = (List<OrderItem>) request.getAttribute("listpayitem");
                }
            %>

            <% if (listpayment != null && !listpayment.isEmpty()){ %>

            <% for (Payments pay : listpayment) {%>
            <form action="#" method="post">
                <div class="container text-center my-4">
                    <a class="btn btn-success btn-lg">OrderId: <%= pay.getOrder_id()%></a>
                </div>
            </form>

            <%
                List<OrderItem> templist = new ArrayList<>();
                if (listpayitem != null) {
                    for (OrderItem oi : listpayitem) {
                        if (pay.getOrder_id() == oi.getOrderid()) {
                            templist.add(oi);
                        }
                    }
                }
            %>

            <% for (OrderItem oi : templist) {%>

            <% for (Phone p : listphone) {%>
            <% if (oi.getPhoneid() == p.getId()) {%>
            <div class="row align-items-center border-bottom pb-3 mb-3">
                <!-- Ảnh sản phẩm -->
                <div class="col-auto">
                    <img src="img/<%= p.getImg()%>" alt="Product Image" class="img-fluid" style="width: 80px; height: auto;">
                </div>

                <!-- Tên + Giá -->
                <div class="col">
                    <h6 class="mb-1"><%= p.getName()%></h6>
                    <span class="text-danger fw-bold"><%= (String.format("%,d", p.getPrice()))%>VND</span>
                </div>

                <!-- Số lượng -->
                <div class="col-auto text-end">


                    <div class="d-flex align-items-center gap-2">
                        <span>Số lượng:  </span>
                        <input type="text" class="form-control text-center" value="<%=oi.getQuantity()%>" style="width: 50px;" disabled>
                    </div>
                </div>
            </div>
            <% } %>

            <% } %>

            <% } %>

            <div class="row align-items-center border-bottom pb-3 mb-3">
                <%
                    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MM-yyyy");
                    String payDateFormatted = sdf.format(pay.getPay_date());
                %>
                <label class="bg-primary text-white btn-lg">
                    Payment Date: <%= payDateFormatted%><br>
                    Amount: <%= String.format("%,d", pay.getAmount()) %>VND<br>
                    Method: <%= pay.getMethod() %>
                </label>

            </div>
            <% } %>

            <% } else { %>
            <div class="container text-center my-5">
                <h5>Lịch sử mua hàng trống.</h5>
            </div>
            <% }%>
            <!-- Form End -->
        </div>

        <!-- JavaScript Libraries -->
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.0/dist/js/bootstrap.bundle.min.js"></script>
        <script src="lib/wow/wow.min.js"></script>
        <script src="lib/easing/easing.min.js"></script>
        <script src="lib/waypoints/waypoints.min.js"></script>
        <script src="lib/counterup/counterup.min.js"></script>
        <script src="lib/owlcarousel/owl.carousel.min.js"></script>

        <!-- Template Javascript -->
        <script src="js/main.js"></script>
    </body>

</html>
