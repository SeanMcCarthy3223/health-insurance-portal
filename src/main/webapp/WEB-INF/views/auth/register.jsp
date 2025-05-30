<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - Health Insurance Portal</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
        <jsp:include page="/WEB-INF/views/shared/header.jsp" />
        
    <main class="container">
        <div class="form-container">
            <h2>Create Your Account</h2>
                
            <!-- Display error messages if any -->
                <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ${error}
                    <span class="alert-close-text">&times;</span>
                    </div>
                </c:if>
                
            <form action="${pageContext.request.contextPath}/register" method="post">
                    <div class="form-group">
                    <label for="username">Username:</label>
                        <input type="text" id="username" name="username" value="${username}" required>
                        <c:if test="${not empty usernameError}">
                            <span class="field-error">${usernameError}</span>
                        </c:if>
                    </div>
                    
                    <div class="form-group">
                    <label for="password">Password:</label>
                        <input type="password" id="password" name="password" required>
                        <c:if test="${not empty passwordError}">
                            <span class="field-error">${passwordError}</span>
                        </c:if>
                    </div>
                    
                    <div class="form-group">
                    <label for="confirmPassword">Confirm Password:</label>
                        <input type="password" id="confirmPassword" name="confirmPassword" required>
                        <c:if test="${not empty confirmPasswordError}">
                            <span class="field-error">${confirmPasswordError}</span>
                        </c:if>
                    </div>
                    
                    <div class="form-group">
                    <label for="email">Email:</label>
                        <input type="email" id="email" name="email" value="${email}" required>
                        <c:if test="${not empty emailError}">
                            <span class="field-error">${emailError}</span>
                        </c:if>
                    </div>
                    
                    <div class="form-group">
                    <label for="firstName">First Name:</label>
                        <input type="text" id="firstName" name="firstName" value="${firstName}" required>
                        <c:if test="${not empty firstNameError}">
                            <span class="field-error">${firstNameError}</span>
                        </c:if>
                    </div>
                    
                    <div class="form-group">
                    <label for="lastName">Last Name:</label>
                        <input type="text" id="lastName" name="lastName" value="${lastName}" required>
                        <c:if test="${not empty lastNameError}">
                            <span class="field-error">${lastNameError}</span>
                        </c:if>
                    </div>
                    
                    <div class="form-group">
                    <label for="dateOfBirth">Date of Birth:</label>
                        <input type="date" id="dateOfBirth" name="dateOfBirth" value="${dateOfBirth}" required>
                        <c:if test="${not empty dateOfBirthError}">
                            <span class="field-error">${dateOfBirthError}</span>
                        </c:if>
                    </div>
                    
                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">Register</button>
                    </div>
                </form>
                
            <p style="text-align: center; margin-top: 20px;">
                Already have an account? <a href="${pageContext.request.contextPath}/login">Login here</a>
            </p>
            </div>
    </main>
    
    <jsp:include page="/WEB-INF/views/shared/footer.jsp" />
</body>
</html>
