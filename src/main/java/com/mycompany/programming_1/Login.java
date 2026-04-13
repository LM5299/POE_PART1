
package com.mycompany.programming_1;

public class Login {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;

    // Stores registered credentials for login verification
    private String registeredUsername;
    private String registeredPassword;

    public Login(String firstName,String lastName,String username, String password, String cellPhoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }
    
    public boolean checkUserName() {
        return username != null
                && username.contains("_")
                && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) return false;

        boolean hasUpper   = password.chars().anyMatch(Character::isUpperCase);
        boolean hasDigit   = password.chars().anyMatch(Character::isDigit);
        boolean hasSpecial = password.chars().anyMatch(c -> !Character.isLetterOrDigit(c));

        return hasUpper && hasDigit && hasSpecial;
    }

    public boolean checkCellPhoneNumber() {
        if (cellPhoneNumber == null) return false;
        // +27 followed by exactly 9 digits (total length = 12, within 10 char limit after country code)
        return cellPhoneNumber.matches("^\\+27[0-9]{9}$");
    }

    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username " +
                   "contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password " +
                   "contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        // Store credentials for later login
        registeredUsername    = username;
        registeredPassword    = password;

        return "Username successfully captured.\n"
                + "Password successfully captured.\n"
                + "Cell phone number successfully added.";
    }

    /**
     * Verifies that login credentials match the registered credentials.
     * @return true if login successful, false otherwise
     */
    public boolean loginUser() {
        return username != null
                && username.equals(registeredUsername)
                && password != null
                && password.equals(registeredPassword);
    }
    

    public String returnLoginStatus() {
        if (loginUser()) {
            // In a full app, first/last name would come from a User profile object
            return "Welcome <user first name>, <user last name> it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    
}
}
    
