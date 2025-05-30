<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/shared/header.jsp" />

    <main>
        <!-- Hero Section -->
        <section class="hero-section">
            <div class="container">
                <h1>Welcome to Health Insurance Portal</h1>
                <p>Your comprehensive solution for managing health insurance policies and claims with ease and confidence.</p>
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
                <h2>Why Choose Our Portal?</h2>
                <div class="feature-cards">
                    <div class="feature-card">
                        <img src="https://placehold.co/80x80/004080/ffffff?text=Policy" alt="Health Insurance Policies" />
                        <h3>Health Insurance Policies</h3>
                        <p>Browse and manage your health insurance policies with comprehensive coverage options tailored to your needs.</p>
                    </div>
                    <div class="feature-card">
                        <img src="https://placehold.co/80x80/004080/ffffff?text=Claims" alt="Easy Claims Process" />
                        <h3>Easy Claims Process</h3>
                        <p>Submit and track your insurance claims effortlessly with our streamlined digital process.</p>
                    </div>
                    <div class="feature-card">
                        <img src="https://placehold.co/80x80/004080/ffffff?text=Support" alt="24/7 Customer Support" />
                        <h3>24/7 Customer Support</h3>
                        <p>Get assistance whenever you need it with our dedicated customer support team available around the clock.</p>
                    </div>
                </div>
            </div>
        </section>

        <!-- Information Section -->
        <section class="info-section">
            <div class="container">
                <h2>Your Health, Our Priority</h2>
                <p>We are committed to providing you with the best health insurance experience. Our portal offers transparency, ease of use, and comprehensive support to ensure your health and financial well-being.</p>
            </div>
        </section>
    </main>

    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>