<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health Insurance Portal - User Profile</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="container">
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
        <div class="main-content">
            <div class="profile-container">
                <h2>My Profile</h2>
                
                <c:if test="${not empty message}">
                    <div class="success-message">
                        <p>${message}</p>
                    </div>
                </c:if>
                
                <c:if test="${not empty error}">
                    <div class="error-message">
                        <p>${error}</p>
                    </div>
                </c:if>
                
                <div class="profile-info">
                    <div class="profile-section">
                        <h3>Personal Information</h3>
                        <table class="profile-table">
                            <tr>
                                <th>Username:</th>
                                <td>${user.username}</td>
                            </tr>
                            <tr>
                                <th>Email:</th>
                                <td>${user.email}</td>
                            </tr>
                            <tr>
                                <th>First Name:</th>
                                <td>${user.firstName}</td>
                            </tr>
                            <tr>
                                <th>Last Name:</th>
                                <td>${user.lastName}</td>
                            </tr>
                            <tr>
                                <th>Date of Birth:</th>
                                <td>${user.dateOfBirth}</td>
                            </tr>
                        </table>
                        
                        <div class="profile-actions">
                            <a href="${pageContext.request.contextPath}/user/edit-profile" class="btn btn-secondary">Edit Profile</a>
                            <a href="${pageContext.request.contextPath}/user/change-password" class="btn btn-secondary">Change Password</a>
                        </div>
                    </div>
                    
                    <div class="profile-section">
                        <h3>Account Summary</h3>
                        <table class="profile-table">
                            <tr>
                                <th>Active Policies:</th>
                                <td>${activePoliciesCount}</td>
                            </tr>
                            <tr>
                                <th>Pending Claims:</th>
                                <td>${pendingClaimsCount}</td>
                            </tr>
                            <tr>
                                <th>Account Created:</th>
                                <td>${user.createdAt}</td>
                            </tr>
                        </table>
                        
                        <div class="profile-actions">
                            <a href="${pageContext.request.contextPath}/policy/list" class="btn btn-primary">View My Policies</a>
                            <a href="${pageContext.request.contextPath}/claim/list" class="btn btn-primary">View My Claims</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        
        <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
    </div>
    
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>
