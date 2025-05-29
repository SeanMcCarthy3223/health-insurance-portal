<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<header>
    <div class="container">
        <div class="logo-container">
            <%-- Updated image source to an online placeholder with "HIP" for the logo --%>
            <img src="https://placehold.co/150x50/004080/white?text=HIP&font=montserrat" alt="Health Insurance Portal Logo" class="logo">
            <a href="${pageContext.request.contextPath}/home" class="portal-name">Health Insurance Portal</a>
        </div>
        <nav class="main-nav">
            <ul>
                <li><a href="${pageContext.request.contextPath}/home" class="${param.activePage == 'home' ? 'active' : ''}">Home</a></li>
                <c:choose>
                    <c:when test="${not empty user}">
                        <%-- Logged-in user navigation --%>
                        <li><a href="${pageContext.request.contextPath}/policy/list" class="${param.activePage == 'policies' ? 'active' : ''}">My Policies</a></li>
                        <li><a href="${pageContext.request.contextPath}/claim/list" class="${param.activePage == 'claims' ? 'active' : ''}">My Claims</a></li>
                        <c:if test="${user.role eq 'ADMIN'}">
                            <li><a href="${pageContext.request.contextPath}/admin/dashboard" class="${param.activePage == 'admin' ? 'active' : ''}">Admin Dashboard</a></li>
                        </c:if>
                        <li class="user-menu">
                            <span class="user-menu-name">${user.firstName} ${user.lastName} &#9662;</span>
                            <div class="dropdown-content">
                                <a href="${pageContext.request.contextPath}/user/profile">My Profile</a>
                                <a href="${pageContext.request.contextPath}/logout">Logout</a>
                            </div>
                        </li>
                    </c:when>
                    <c:otherwise>
                        <%-- Guest user navigation --%>
                        <li><a href="${pageContext.request.contextPath}/login" class="btn btn-primary-outline">Login</a></li>
                        <li><a href="${pageContext.request.contextPath}/register" class="btn btn-secondary-outline">Register</a></li>
                    </c:otherwise>
                </c:choose>
            </ul>
        </nav>
    </div>
</header>
