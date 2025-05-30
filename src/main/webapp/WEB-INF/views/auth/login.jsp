<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
    <main class="container">
        <div class="form-container">
                <h2>Login to Your Account</h2>
                
            <!-- Display error messages if any -->
                <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ${error}
                    <span class="alert-close-text">&times;</span>
                    </div>
                </c:if>
                
            <!-- Display success messages if any -->
                <c:if test="${not empty message}">
                <div class="alert alert-success">
                    ${message}
                    <span class="alert-close-text">&times;</span>
                    </div>
                </c:if>
                
            <form action="${pageContext.request.contextPath}/login" method="post">
                    <div class="form-group">
                    <label for="username">Username:</label>
                        <input type="text" id="username" name="username" required>
                    </div>
                    
                    <div class="form-group">
                    <label for="password">Password:</label>
                        <input type="password" id="password" name="password" required>
                    </div>
                    
                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">Login</button>
                    </div>
                </form>
                
            <p style="text-align: center; margin-top: 20px;">
                Don't have an account? <a href="${pageContext.request.contextPath}/register">Register here</a>
            </p>
            </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
