package service;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;

public class UserService {
    private UserDAO userDAO;
    
    public UserService() {
        this.userDAO = new UserDAO();
    }
    
    public boolean registerUser(String username, String email, String password) {
        // Validate input
        if (username == null || username.trim().isEmpty() || 
            email == null || email.trim().isEmpty() || 
            password == null || password.length() < 6) {
            return false;
        }
        
        // Check if user already exists
        if (userDAO.getUserByUsername(username) != null) {
            return false;
        }
        
        // Create new user
        String salt = PasswordUtil.generateSalt();
        String passwordHash = PasswordUtil.hashPassword(password, salt);
        
        User user = new User(username, email, passwordHash, salt);
        return userDAO.createUser(user);
    }
    
    public User loginUser(String username, String password) {
        return userDAO.authenticateUser(username, password);
    }
}