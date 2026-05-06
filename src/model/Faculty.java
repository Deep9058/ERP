package model;

public class Faculty {
    private int fid;
    private String name;
    private String branch;
    private String email;
    private String phone;

    public int getFid() {
        return fid;
    }

    public void setFid(int fid) {
        this.fid = fid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "Faculty{" +
                "fid=" + fid +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Faculty(int fid, String name, String branch, String email, String phone) {
        this.fid = fid;
        this.name = name;
        this.branch = branch;
        this.email = email;
        this.phone = phone;
    }
}
