<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Page Not Found - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/shared/header.jsp" />

    <main class="container">
        <div class="error-page-container">
            <img src="https://via.placeholder.com/100x100/dc3545/ffffff?text=404" alt="404 Error" />
            <h1>Page Not Found</h1>
            <p>The page you are looking for could not be found.</p>
            <p>Please check the URL or navigate back to the home page.</p>
            
            <div class="error-actions">
                <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Go to Home</a>
                <a href="javascript:history.back()" class="btn btn-secondary">Go Back</a>
            </div>
        </div>
    </main>

    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
