package com.sdet.config;

public class EnvironmentConfig {

    public static String getAPIUsername() {

        return System.getenv("API_USERNAME");
    }
    
    public static String getAPIPassword() {
    	
        return System.getenv("API_PASSWORD");
    }
    

    public static void main(String[] args) {

        String username = getAPIUsername();
        String password = getAPIPassword();

        System.out.println("API Username: " + username);
        System.out.println("Password loaded: " + (password != null));
    }
}