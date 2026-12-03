package model;

import java.sql.Timestamp;

public class User {
    int       id;           // ID　シーケンスの値を利用
    String    loginId;      // ログインID
    String    password;     // Bcriptでハッシュ化したパスワード
    String    name;         // 名前
    String    role;         // 役割
    String    status;       // 状態
    Timestamp createDate;   // 登録日時

    public User() {
        super();
    }

    public User(int id, String loginId, String password, String name, String role, String status,
            Timestamp createDate) {
        super();
        this.id         = id;
        this.loginId    = loginId;
        this.password   = password;
        this.name       = name;
        this.role       = role;
        this.status     = status;
        this.createDate = createDate;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", loginId=" + loginId + ", password=" + password + ", name="
                + name + ", role=" + role + ", status=" + status + ", createDate=" + createDate
                + "]";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Timestamp createDate) {
        this.createDate = createDate;
    }

}
