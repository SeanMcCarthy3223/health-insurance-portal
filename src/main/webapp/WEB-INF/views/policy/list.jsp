<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Policies - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/shared/header.jsp" />

    <main class="container">
        <h1>My Policies</h1>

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

        <!-- Check if policies list exists and is not empty -->
        <c:choose>
            <c:when test="${not empty policies and policies.size() > 0}">
                <table class="content-table">
                    <thead>
                        <tr>
                            <th>Policy Number</th>
                            <th>Policy Type</th>
                            <th>Coverage Level</th>
                            <th>Premium</th>
                            <th>Start Date</th>
                            <th>End Date</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="policy" items="${policies}">
                            <tr>
                                <td><c:out value="${policy.policyNumber}" /></td>
                                <td><c:out value="${policy.policyType}" /></td>
                                <td><c:out value="${policy.coverageLevel}" /></td>
                                <td><fmt:formatNumber value="${policy.premiumAmount}" type="currency" currencySymbol="$" /></td>
                                <td><fmt:formatDate value="${policy.startDate}" pattern="MM/dd/yyyy" /></td>
                                <td><fmt:formatDate value="${policy.endDate}" pattern="MM/dd/yyyy" /></td>
                                <td><span class="status-${policy.status.toLowerCase()}"><c:out value="${policy.status}" /></span></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/policy/details?id=${policy.id}" class="btn btn-secondary btn-sm">View Details</a>
                                    <%-- Add other actions like Renew, Cancel if applicable --%>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <!-- Display when no policies are found -->
                <div class="alert alert-info">
                    <h3>No Policies Found</h3>
                    <p>You do not have any policies at the moment.</p>
                    <p>Get started by browsing our available insurance policies.</p>
                    <br>
                    <a href="${pageContext.request.contextPath}/policy/browse" class="btn btn-primary" style="margin-top:10px;">Browse Available Policies</a>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
