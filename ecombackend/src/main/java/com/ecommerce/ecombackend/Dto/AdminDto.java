package com.ecommerce.ecombackend.Dto;

public class AdminDto {
    private int adminid;
    private String adminname;
    private String adminemail;
    private boolean admin = true;
    public int getAdminid() {
        return adminid;
    }
    public void setAdminid(int adminid) {
        this.adminid = adminid;
    }
    public String getAdminname() {
        return adminname;
    }
    public void setAdminname(String adminname) {
        this.adminname = adminname;
    }
    public String getAdminemail() {
        return adminemail;
    }
    public void setAdminemail(String adminemail) {
        this.adminemail = adminemail;
    }
    public boolean isAdmin() {
        return admin;
    }
    public void setAdmin(boolean admin) {
        this.admin = admin;
    }
    
}
