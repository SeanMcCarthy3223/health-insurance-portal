<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
    <main class="container">
        <div class="error-page-container">
            <img src="https://via.placeholder.com/100x100/dc3545/ffffff?text=ERR" alt="Error" />
            <h1>An Error Occurred</h1>
                
            <c:if test="${not empty errorMessage}">
                <div class="error-detail">
                    <p><strong>Error Message:</strong> ${errorMessage}</p>
                </div>
                </c:if>
            
            <c:if test="${not empty exception}">
                <div class="error-detail">
                    <p><strong>Error Type:</strong> ${pageContext.exception.getClass().getName()}</p>
                </div>
            </c:if>
        
            <p>We apologize for the inconvenience. Please try again or contact support if the problem persists.</p>

            <div class="error-actions">
                <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Go to Home</a>
                <a href="javascript:history.back()" class="btn btn-secondary">Go Back</a>
    </div>
        </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
