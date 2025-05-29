<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health Insurance Portal - Footer</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <footer class="site-footer">
        <div class="footer-content">
            <div class="footer-section">
                <h3>About Us</h3>
                <p>Health Insurance Portal provides comprehensive Medicare and Medicaid services to individuals and families.</p>
            </div>
            
            <div class="footer-section">
                <h3>Quick Links</h3>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/home">Home</a></li>
                    <li><a href="${pageContext.request.contextPath}/policy/list">Policies</a></li>
                    <li><a href="${pageContext.request.contextPath}/claim/list">Claims</a></li>
                </ul>
            </div>
            
            <div class="footer-section">
                <h3>Contact Us</h3>
                <p>Email: support@healthinsurance.com</p>
                <p>Phone: (555) 123-4567</p>
            </div>
        </div>
        
        <div class="footer-bottom">
            <p>&copy; 2025 Health Insurance Portal. All rights reserved.</p>
        </div>
    </footer>
</body>
</html>
