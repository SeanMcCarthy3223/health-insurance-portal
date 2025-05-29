<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health Insurance Portal - Admin Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <div class="container">
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
        <div class="main-content">
            <div class="admin-dashboard">
                <h2>Admin Dashboard</h2>
                
                <div class="dashboard-stats">
                    <div class="stat-card">
                        <div class="stat-value">${totalUsers}</div>
                        <div class="stat-label">Total Users</div>
                    </div>
                    
                    <div class="stat-card">
                        <div class="stat-value">${customerUsers}</div>
                        <div class="stat-label">Customers</div>
                    </div>
                    
                    <div class="stat-card">
                        <div class="stat-value">${agentUsers}</div>
                        <div class="stat-label">Agents</div>
                    </div>
                    
                    <div class="stat-card">
                        <div class="stat-value">${adminUsers}</div>
                        <div class="stat-label">Administrators</div>
                    </div>
                </div>
                
                <div class="admin-actions">
                    <h3>Administrative Actions</h3>
                    <div class="action-buttons">
                        <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-primary">Manage Users</a>
                        <a href="${pageContext.request.contextPath}/admin/policies" class="btn btn-primary">Manage Policies</a>
                        <a href="${pageContext.request.contextPath}/admin/claims" class="btn btn-primary">Manage Claims</a>
                    </div>
                </div>
                
                <div class="admin-section">
                    <h3>System Information</h3>
                    <table class="admin-table">
                        <tr>
                            <th>Server Time:</th>
                            <td>${serverTime}</td>
                        </tr>
                        <tr>
                            <th>Java Version:</th>
                            <td>${javaVersion}</td>
                        </tr>
                        <tr>
                            <th>Database Status:</th>
                            <td>${databaseStatus}</td>
                        </tr>
                    </table>
                </div>
            </div>
        </div>
        
        <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
    </div>
    
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>
