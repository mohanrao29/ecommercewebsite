package com.validations;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validations {
	public static boolean validateName(String name) {
        String regex = "^[a-zA-Z'-]+$"; // Regular expression for name validation
        
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(name);
        
        return matcher.matches();
    }
	public static boolean validateEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"; // Regular expression for email validation
        
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        
        return matcher.matches();
    }
	public static boolean validatePassword(String password) {
        // Regex pattern for password validation: at least 8 characters including at least one uppercase, one lowercase, one digit, and one special character
        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
        
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(password);
        
        return matcher.matches();
    }
}
