<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Claims - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
    <jsp:include page="/WEB-INF/views/shared/header.jsp" />

    <main class="container">
        <h1>My Claims</h1>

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
        
        <!-- Action button to submit new claim -->
        <div class="form-actions" style="text-align: right; margin-bottom: 20px;">
             <a href="${pageContext.request.contextPath}/claim/submit" class="btn btn-primary">Submit New Claim</a>
        </div>

        <!-- Check if claims list exists and is not empty -->
        <c:choose>
            <c:when test="${not empty claims and claims.size() > 0}">
                <table class="content-table">
                    <thead>
                        <tr>
                            <th>Claim Number</th>
                            <th>Policy Number</th>
                            <th>Service Date</th>
                            <th>Provider Name</th>
                            <th>Claim Amount</th>
                            <th>Approved Amount</th>
                            <th>Status</th>
                            <th>Submission Date</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="claim" items="${claims}">
                            <tr>
                                <td><c:out value="${claim.claimNumber}" /></td>
                                <td><c:out value="${policyNumberMap[claim.policyId]}" /></td>
                                <td><fmt:formatDate value="${claim.serviceDate}" pattern="MM/dd/yyyy" /></td>
                                <td><c:out value="${claim.providerName}" /></td>
                                <td><fmt:formatNumber value="${claim.claimAmount}" type="currency" currencySymbol="$" /></td>
                                <td>
                                    <c:choose>
                                        <c:when test="${not empty claim.approvedAmount}">
                                            <fmt:formatNumber value="${claim.approvedAmount}" type="currency" currencySymbol="$" />
                                        </c:when>
                                        <c:otherwise>
                                            N/A
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td><span class="status-${claim.status.toLowerCase()}"><c:out value="${claim.status}" /></span></td>
                                <td><fmt:formatDate value="${claim.submissionDate}" pattern="MM/dd/yyyy" /></td>
                                <td>
                                    <a href="${pageContext.request.contextPath}/claim/details?id=${claim.id}" class="btn btn-secondary btn-sm">View Details</a>
                                    <%-- Add other actions if applicable --%>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:when>
            <c:otherwise>
                <!-- Display when no claims are found -->
                <div class="alert alert-info">
                    <h3>No Claims Found</h3>
                    <p>You do not have any claims at the moment.</p>
                    <p>If you need to submit a claim for medical services, click the button above to get started.</p>
                </div>
            </c:otherwise>
        </c:choose>
    </main>

    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
