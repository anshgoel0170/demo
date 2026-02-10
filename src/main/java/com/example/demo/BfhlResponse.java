package com.example.demo;

public class BfhlResponse {
    private boolean is_success;
    private String official_email;
    private Object data;

    public BfhlResponse(boolean is_success, String official_email, Object data) {
        this.is_success = is_success;
        this.official_email = official_email;
        this.data = data;
    }

    // Standard Getters and Setters
    public boolean isIs_success() { return is_success; }
    public String getOfficial_email() { return official_email; }
    public Object getData() { return data; }
}