    <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <!DOCTYPE html>
<html lang="en">
    <head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health Insurance Portal - Home</title>
    <%-- This link is correct if styles.css is in webapp/css/ --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
    </head>
    <body>
    <jsp:include page="/WEB-INF/views/shared/header.jsp" />

    <main>
        <!-- Hero Section -->
        <section class="hero-section">
            <div class="container">
                <h1>Welcome to Health Insurance Portal</h1>
                <p>Your trusted partner for Medicare and Medicaid services.</p>
                <c:if test="${empty user}">
                    <div class="cta-buttons">
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-primary">Login</a>
                        <a href="${pageContext.request.contextPath}/register" class="btn btn-secondary">Register</a>
                    </div>
                </c:if>
            </div>
        </section>

        <!-- Features Section -->
        <section class="features-section">
            <div class="container">
                <h2>Our Key Features</h2>
                <div class="feature-cards">
                    <div class="feature-card">
                        <%-- Updated image source to an online placeholder --%>
                        <img src="https://placehold.co/60x60/0056b3/white?text=Policy" alt="Policy Icon">
                        <h3>Health Insurance Policies</h3>
                        <p>Explore a wide range of health insurance policies tailored to your needs.</p>
                    </div>
                    <div class="feature-card">
                        <%-- Updated image source to an online placeholder --%>
                        <img src="https://placehold.co/60x60/0056b3/white?text=Claim" alt="Claim Icon">
                        <h3>Easy Claims Process</h3>
                        <p>Submit and track your claims with our hassle-free online process.</p>
                    </div>
                    <div class="feature-card">
                        <%-- Updated image source to an online placeholder --%>
                        <img src="https://placehold.co/60x60/0056b3/white?text=Support" alt="Support Icon">
                        <h3>24/7 Customer Support</h3>
                        <p>Our dedicated support team is here to assist you around the clock.</p>
                    </div>
                </div>
            </div>
        </section>

        <!-- Information Section -->
        <section class="info-section">
            <div class="container">
                <h2>Why Choose Us?</h2>
                <p>We provide comprehensive health insurance solutions with a focus on customer satisfaction and transparency. Our platform makes it easy to manage your policies, file claims, and get the support you need.</p>
                <p>Whether you are looking for individual plans, family coverage, or specialized Medicare/Medicaid options, we have you covered.</p>
            </div>
        </section>
    </main>

    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />

    <script src="${pageContext.request.contextPath}/js/script.js"></script>
    </body>
    </html>