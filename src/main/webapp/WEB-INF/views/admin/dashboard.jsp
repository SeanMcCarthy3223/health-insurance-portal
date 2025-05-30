<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
    <main class="container">
        <h1>Admin Dashboard</h1>
                
        <!-- Dashboard Statistics -->
                <div class="dashboard-stats">
                    <div class="stat-card">
                <h3>Total Users</h3>
                <p>${totalUsers}</p>
                    </div>
                    <div class="stat-card">
                <h3>Customers</h3>
                <p>${customerUsers}</p>
                    </div>
                    <div class="stat-card">
                <h3>Agents</h3>
                <p>${agentUsers}</p>
                    </div>
                    <div class="stat-card">
                <h3>Administrators</h3>
                <p>${adminUsers}</p>
                    </div>
                </div>
                
        <!-- Admin Actions -->
                <div class="admin-actions">
            <h2>Administrative Actions</h2>
            <ul>
                <li><a href="${pageContext.request.contextPath}/admin/users">Manage Users</a></li>
                <li><a href="${pageContext.request.contextPath}/admin/policies">Manage Policies</a></li>
                <li><a href="${pageContext.request.contextPath}/admin/claims">Manage Claims</a></li>
            </ul>
                </div>
                
        <!-- System Information -->
        <div class="profile-container">
            <h2>System Information</h2>
            <table class="content-table">
                <tbody>
                    <tr>
                        <td><strong>Server Time:</strong></td>
                        <td>${serverTime}</td>
                        </tr>
                        <tr>
                        <td><strong>Java Version:</strong></td>
                        <td>${javaVersion}</td>
                        </tr>
                    <tr>
                        <td><strong>Database Status:</strong></td>
                        <td>${databaseStatus}</td>
                    </tr>
                </tbody>
            </table>
    </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
