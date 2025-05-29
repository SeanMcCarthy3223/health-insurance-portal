<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Health Insurance Portal - Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
    <main>
        <div class="container error-page-container">
            <%-- Updated image source to an online placeholder for the error icon --%>
            <img src="https://placehold.co/80x80/dc3545/white?text=Error" alt="Error Icon">
            <h1>An Error Occurred</h1>
                
            <c:if test="${not empty errorMessage}">
                <p class="error-detail"><strong>Message:</strong> ${errorMessage}</p>
                    </c:if>

            <c:if test="${not empty exception}">
                <p class="error-detail"><strong>Error Type:</strong> ${exception.getClass().getName()}</p>
                <%-- For security reasons, avoid printing stack trace in production.
                     This is just for demonstration if detailed error info is needed.
                <c:if test="${pageContext.exception != null}">
                    <pre style="text-align: left; background: #fdd; padding: 10px; border-radius: 5px; overflow-x: auto;">
                        <c:forEach var="traceElement" items="${pageContext.exception.stackTrace}">
                            ${traceElement}
                        </c:forEach>
                    </pre>
                </c:if>
                --%>
            </c:if>
        
            <p>We apologize for the inconvenience. Please try again later or contact support if the issue persists.</p>

            <div class="error-actions">
                <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Return to Home</a>
                <button onclick="history.back()" class="btn btn-secondary">Go Back</button>
    </div>
        </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
    <script src="${pageContext.request.contextPath}/js/script.js"></script>
</body>
</html>
