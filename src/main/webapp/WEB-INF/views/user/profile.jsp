<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Profile - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
    <main class="container">
        <h1>User Profile</h1>
                
        <!-- Display success messages if any -->
                <c:if test="${not empty message}">
            <div class="alert alert-success">
                ${message}
                <span class="alert-close-text">&times;</span>
                    </div>
                </c:if>
                
        <!-- Display error messages if any -->
                <c:if test="${not empty error}">
            <div class="alert alert-danger">
                ${error}
                <span class="alert-close-text">&times;</span>
                    </div>
                </c:if>
                
        <!-- Profile Information -->
        <div class="profile-container">
            <h2>Personal Information</h2>
            <table class="content-table">
                <tbody>
                    <tr>
                        <td><strong>Username:</strong></td>
                        <td><c:out value="${user.username}" /></td>
                    </tr>
                    <tr>
                        <td><strong>Email:</strong></td>
                        <td><c:out value="${user.email}" /></td>
                    </tr>
                    <tr>
                        <td><strong>First Name:</strong></td>
                        <td><c:out value="${user.firstName}" /></td>
                            </tr>
                            <tr>
                        <td><strong>Last Name:</strong></td>
                        <td><c:out value="${user.lastName}" /></td>
                            </tr>
                    <tr>
                        <td><strong>Date of Birth:</strong></td>
                        <td><fmt:formatDate value="${user.dateOfBirth}" pattern="MM/dd/yyyy" /></td>
                    </tr>
                </tbody>
                        </table>
                        
                        <div class="profile-actions">
                <a href="${pageContext.request.contextPath}/user/edit" class="btn btn-primary">Edit Profile</a>
                <a href="${pageContext.request.contextPath}/user/change-password" class="btn btn-secondary">Change Password</a>
                        </div>
                    </div>

        <!-- Account Summary -->
        <div class="account-summary">
            <h2>Account Summary</h2>
            <table class="content-table">
                <tbody>
                    <tr>
                        <td><strong>Active Policies:</strong></td>
                        <td>${activePoliciesCount}</td>
                    </tr>
                    <tr>
                        <td><strong>Pending Claims:</strong></td>
                        <td>${pendingClaimsCount}</td>
                    </tr>
                    <tr>
                        <td><strong>Member Since:</strong></td>
                        <td><fmt:formatDate value="${user.createdAt}" pattern="MM/dd/yyyy" /></td>
                    </tr>
                </tbody>
            </table>
        
            <div class="profile-actions">
                <a href="${pageContext.request.contextPath}/policy/list" class="btn btn-primary">View My Policies</a>
                <a href="${pageContext.request.contextPath}/claim/list" class="btn btn-secondary">View My Claims</a>
    </div>
        </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
