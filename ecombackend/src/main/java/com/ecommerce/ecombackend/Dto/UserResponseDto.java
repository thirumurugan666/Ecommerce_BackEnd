package com.ecommerce.ecombackend.Dto;

public class UserResponseDto {
    private int userid;
    private String username;
    private String useremail;
    private String useraddress;
    private boolean user = true;
    
    public int getUserid() {
        return userid;
    }
    public void setUserid(int userid) {
        this.userid = userid;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getUseremail() {
        return useremail;
    }
    public void setUseremail(String useremail) {
        this.useremail = useremail;
    }
    public String getUseraddress() {
        return useraddress;
    }
    public void setUseraddress(String useraddress) {
        this.useraddress = useraddress;
    }
    public UserResponseDto()
    {

    }
    public boolean isUser() {
        return user;
    }
    public void setUser(boolean user) {
        this.user = user;
    }

}
