<%-- 
    Document   : home
    Created on : Jun 23, 2025, 8:33:46 PM
    Author     : duynu
--%>

<%@page import="java.util.List"%>
<%@page import="model.OrderItem"%>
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
    //List<OrderItem> listitem = (List<OrderItem>) session.getAttribute("listitem");
%>
<!DOCTYPE html>
<!DOCTYPE html>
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
                        <% }%>
                    </nav>
                </div>
            </div>
        </div>
        <!-- Header End -->


        <!-- Hero Start -->
        <div class="container-fluid p-5 mb-5 bg-dark text-secondary">
            <div class="row g-5 py-5">
                <div class="col-12 wow fadeIn" data-wow-delay="0.1s">
                    <h1 class="display-1 text-secondary text-center mb-0">GROUP 1</h1>
                </div>
                <!--Start Search -->
                <form class="d-flex d-flex justify-content-center mt-5" role="search" action="search" method="post">
                    <input class="form-control w-50 me-2" type="search" placeholder="Search for products..." aria-label="Search" name="search">
                    <button class="btn btn-outline-success" type="submit">Search</button>
                </form>
                <!-- End Search -->
                <div class="col-lg-4 wow fadeIn" data-wow-delay="0.1s">
                    <img class="img-fluid rounded mb-3" src="img/home-1.jpg">
                    <p>
                        <i class="bi bi-arrow-down animate-up-down" style="font-size: 3rem;"></i>
                    </p>
                    <p class="mb-0">
                        Với hơn <strong>5 năm kinh nghiệm</strong> trong ngành công nghệ, <strong>MOBILEStore</strong> tự hào là điểm đến tin cậy cho khách hàng yêu thích smartphone chính hãng. Chúng tôi cam kết cung cấp sản phẩm chất lượng, giá cạnh tranh cùng dịch vụ hậu mãi tận tâm..
                    </p>
                </div>
                <div class="col-lg-4 wow fadeIn" data-wow-delay="0.3s" style="min-height: 500px;">
                    <div class="position-relative h-100">
                        <img class="position-absolute w-100 h-100 rounded" src="img/sontung1.jpg" style="object-fit: cover;">
                    </div>
                </div>
                <div class="col-lg-4 wow fadeIn" data-wow-delay="0.5s">
                    <p>
                        Mua điện thoại hôm nay – nhận ngay ưu đãi hấp dẫn! MOBILEStore tặng kèm sạc nhanh chính hãng và hỗ trợ trả góp 0% lãi suất. Đừng bỏ lỡ cơ hội sở hữu siêu phẩm với giá cực tốt!.
                    </p>
                    <p>
                        <i class="bi bi-arrow-up animate-up-down" style="font-size: 3rem;"></i>
                    </p>
                    <img class="img-fluid rounded" src="img/home-3.jpg">
                </div>
            </div>
        </div>
        <!-- Hero End -->

        <!-- Footer Start -->
        <div class="container-fluid bg-dark text-secondary px-5">
            <div class="row gx-5 wow fadeIn" data-wow-delay="0.1s">
                <div class="col-lg-8 col-md-6">
                    <div class="row gx-5">
                        <div class="col-lg-4 col-md-12 pt-5 mb-5">
                            <h3 class="text-light mb-4">Get In Touch</h3>
                            <div class="d-flex mb-2">
                                <i class="bi bi-geo-alt text-primary me-2"></i>
                                <p class="mb-0">123 Street, New York, USA</p>
                            </div>
                            <div class="d-flex mb-2">
                                <i class="bi bi-envelope-open text-primary me-2"></i>
                                <p class="mb-0">info@example.com</p>
                            </div>
                            <div class="d-flex mb-2">
                                <i class="bi bi-telephone text-primary me-2"></i>
                                <p class="mb-0">+012 345 67890</p>
                            </div>
                            <div class="d-flex mt-4">
                                <a class="btn btn-primary btn-square rounded-circle me-2" href="#"><i
                                        class="fab fa-twitter"></i></a>
                                <a class="btn btn-primary btn-square rounded-circle me-2" href="#"><i
                                        class="fab fa-facebook-f"></i></a>
                                <a class="btn btn-primary btn-square rounded-circle me-2" href="#"><i
                                        class="fab fa-linkedin-in"></i></a>
                                <a class="btn btn-primary btn-square rounded-circle" href="#"><i
                                        class="fab fa-instagram"></i></a>
                            </div>
                        </div>
                        <div class="col-lg-4 col-md-12 pt-0 pt-lg-5 mb-5">
                            <h3 class="text-light mb-4">Quick Links</h3>
                            <div class="d-flex flex-column justify-content-start">
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Home</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>About Us</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Food Menu</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Our Chefs</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Latest Blog</a>
                                <a class="text-secondary" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Contact Us</a>
                            </div>
                        </div>
                        <div class="col-lg-4 col-md-12 pt-0 pt-lg-5 mb-5">
                            <h3 class="text-light mb-4">More Links</h3>
                            <div class="d-flex flex-column justify-content-start">
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Home</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>About Us</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Food Menu</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Our Chefs</a>
                                <a class="text-secondary mb-2" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Latest Blog</a>
                                <a class="text-secondary" href="#"><i
                                        class="bi bi-arrow-right text-primary me-2"></i>Contact Us</a>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-lg-4 col-md-6">
                    <div class="d-flex flex-column align-items-center justify-content-center text-center h-100 p-5"
                         style="background: #111111;">
                        <h3 class="text-white mb-4">Newsletter</h3>
                        <h6 class="text-uppercase text-light mb-2">Subscribe Our Newsletter</h6>
                        <p class="small text-secondary">Amet justo diam dolor rebum lorem sit stet sea justo kasd</p>
                        <form action="">
                            <div class="input-group">
                                <input type="text" class="form-control border-white p-3" placeholder="Your Email">
                                <button class="btn btn-primary">Sign Up</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
        <div class="container-fluid py-4 py-lg-0 px-5" style="background: #111111;">
            <div class="row gx-5">
                <div class="col-lg-8">
                    <div class="py-lg-4 text-center">
                        <p class="text-secondary mb-0">&copy; <a class="text-light fw-bold" href="#">Your Site Name</a>. All
                            Rights Reserved. Distributed by <a class="text-light fw-bold"
                                                               href="https://themewagon.com">ThemeWagon</a></p>
                    </div>
                </div>
                <div class="col-lg-4">
                    <div class="py-lg-4 text-center credit">
                        <!--/*** This template is free as long as you keep the below author’s credit link/attribution link/backlink. ***/-->
                        <!--/*** If you'd like to use the template without the below author’s credit link/attribution link/backlink, ***/-->
                        <!--/*** you can purchase the Credit Removal License from "https://htmlcodex.com/credit-removal". ***/-->
                        <p class="text-light mb-0">Designed by <a class="text-light fw-bold" target="_blank"
                                                                  href="https://htmlcodex.com">HTML Codex</a></p>
                    </div>
                </div>
            </div>
        </div>
        <!-- Footer End -->


        <!-- Back to Top -->
        <a href="#" class="btn btn-dark py-3 fs-4 back-to-top"><i class="bi bi-arrow-up"></i></a>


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
