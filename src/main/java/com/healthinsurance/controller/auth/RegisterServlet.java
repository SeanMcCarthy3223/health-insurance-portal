package com.healthinsurance.controller.auth;

import com.healthinsurance.model.User;
import com.healthinsurance.service.UserService;
import com.healthinsurance.util.ServiceLocator;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Servlet controller for user registration.
 * This servlet handles user registration requests.
 */
public class RegisterServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final Logger logger = LogManager.getLogger(RegisterServlet.class);
    private UserService userService;
    
    /**
     * Initialize the servlet.
     */
    @Override
    public void init() throws ServletException {
        super.init();
        userService = ServiceLocator.getUserService();
    }
    
    /**
     * Handle GET requests.
     * Displays the registration form.
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.debug("RegisterServlet: doGet");
        
        // Check if user is already logged in
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            // Redirect to home page
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        // Forward to registration page
        request.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(request, response);
    }
    
    /**
     * Handle POST requests.
     * Processes the registration form submission.
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        logger.debug("RegisterServlet: doPost");
        
        // Get form parameters
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String email = request.getParameter("email");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String dateOfBirthStr = request.getParameter("dateOfBirth");
        
        // Validate input
        boolean hasError = false;
        
        if (username == null || username.trim().isEmpty()) {
            request.setAttribute("usernameError", "Username is required");
            hasError = true;
        }
        
        if (password == null || password.trim().isEmpty()) {
            request.setAttribute("passwordError", "Password is required");
            hasError = true;
        }
        
        if (confirmPassword == null || !confirmPassword.equals(password)) {
            request.setAttribute("confirmPasswordError", "Passwords do not match");
            hasError = true;
        }
        
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            request.setAttribute("emailError", "Valid email is required");
            hasError = true;
        }
        
        if (firstName == null || firstName.trim().isEmpty()) {
            request.setAttribute("firstNameError", "First name is required");
            hasError = true;
        }
        
        if (lastName == null || lastName.trim().isEmpty()) {
            request.setAttribute("lastNameError", "Last name is required");
            hasError = true;
        }
        
        // Parse date of birth
        Date dateOfBirth = null;
        if (dateOfBirthStr != null && !dateOfBirthStr.trim().isEmpty()) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                dateOfBirth = sdf.parse(dateOfBirthStr);
            } catch (ParseException e) {
                request.setAttribute("dateOfBirthError", "Invalid date format");
                hasError = true;
            }
        } else {
            request.setAttribute("dateOfBirthError", "Date of birth is required");
            hasError = true;
        }
        
        // If there are validation errors, redisplay the form
        if (hasError) {
            // Preserve entered values
            request.setAttribute("username", username);
            request.setAttribute("email", email);
            request.setAttribute("firstName", firstName);
            request.setAttribute("lastName", lastName);
            request.setAttribute("dateOfBirth", dateOfBirthStr);
            
            request.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(request, response);
            return;
        }
        
        // Create user object
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setDateOfBirth(dateOfBirth);
        user.setRole("CUSTOMER"); // Default role for new registrations
        
        // Register the user
        User registeredUser = userService.register(user, password);
        
        if (registeredUser != null) {
            // Registration successful
            logger.info("User registered successfully: {}", username);
            
            // Set success message and redirect to login page
            request.getSession().setAttribute("message", "Registration successful. Please log in.");
            response.sendRedirect(request.getContextPath() + "/login");
        } else {
            // Registration failed
            logger.warn("Registration failed for user: {}", username);
            
            // Preserve entered values
            request.setAttribute("username", username);
            request.setAttribute("email", email);
            request.setAttribute("firstName", firstName);
            request.setAttribute("lastName", lastName);
            request.setAttribute("dateOfBirth", dateOfBirthStr);
            
            // Set error message
            request.setAttribute("error", "Registration failed. Username or email may already be in use.");
            request.getRequestDispatcher("/WEB-INF/views/auth/register.jsp").forward(request, response);
        }
    }
}
